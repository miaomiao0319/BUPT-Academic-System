import edu.caams.application.auth.SessionContext;
import edu.caams.application.enrollment.EnrollmentService;
import edu.caams.domain.account.Role;
import edu.caams.domain.enrollment.*;
import edu.caams.domain.scheduling.*;
import edu.caams.domain.shared.BusinessException;
import edu.caams.domain.student.Student;
import edu.caams.infrastructure.persistence.memory.InMemoryEnrollmentStore;
import java.util.List;
import java.time.*;
public final class CoreSmoke {
    static int passed=0;
    static void check(String name,boolean success){if(!success)throw new AssertionError(name);System.out.println("PASS "+name);passed++;}
    static boolean rejects(String code,Runnable r){try{r.run();return false;}catch(BusinessException e){return e.code().equals(code);}}
    static EnrollmentService service(InMemoryEnrollmentStore s,long id,Role r){return new EnrollmentService(s,new SessionContext(id,r),Clock.systemUTC(),EnrollmentService.defaultRules());}
    public static void main(String[] args){
        var store=new InMemoryEnrollmentStore();var slot=new TimeSlot(1,1,2);
        store.putOffering(new CourseOffering(1,1,11,1,OfferingStatus.PUBLISHED,List.of(slot)));
        store.putOffering(new CourseOffering(2,1,12,2,OfferingStatus.PUBLISHED,List.of(new TimeSlot(1,2,3))));
        store.putOffering(new CourseOffering(3,1,11,2,OfferingStatus.PUBLISHED,List.of(new TimeSlot(1,4,5))));
        var s=service(store,1,Role.STUDENT);check("enroll",s.enroll(1).active());
        check("duplicate",rejects("DUPLICATE",()->s.enroll(1)));check("capacity",rejects("FULL",()->service(store,2,Role.STUDENT).enroll(1)));
        check("time conflict",rejects("TIME_CONFLICT",()->s.enroll(2)));check("same course",rejects("SAME_COURSE",()->s.enroll(3)));
        check("withdraw",!s.withdraw(1).active());check("reenroll",s.enroll(1).active());
        check("wrong role",rejects("FORBIDDEN",()->service(store,1,Role.TEACHER).enroll(1)));
        store.putOffering(new CourseOffering(1,1,11,1,OfferingStatus.CLOSED,List.of(slot)));check("closed",rejects("NOT_OPEN",()->s.withdraw(1)));
        try{store.inTransaction(t->{t.save(Enrollment.create(2,1,Instant.now()));throw new IllegalStateException();});}catch(IllegalStateException ignored){}
        check("rollback",store.inTransaction(t->t.activeCount(1))==1);
        check("adjacent",!slot.overlaps(new TimeSlot(1,3,4)));check("invalid student",rejects("INVALID_INPUT",()->new Student(0,"","x","x","x")));
        System.out.println("TOTAL PASS "+passed);
    }
}
