package edu.caams.application.enrollment;
import edu.caams.application.auth.SessionContext;
import edu.caams.domain.account.Role;
import edu.caams.domain.enrollment.*;
import edu.caams.domain.scheduling.*;
import edu.caams.domain.shared.BusinessException;
import edu.caams.infrastructure.persistence.memory.InMemoryEnrollmentStore;
import org.junit.jupiter.api.*;
import java.time.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class EnrollmentServiceTest {
    private InMemoryEnrollmentStore store;
    private EnrollmentService service(long id,Role role){return new EnrollmentService(store,new SessionContext(id,role),Clock.fixed(Instant.parse("2026-12-17T00:00:00Z"),ZoneOffset.UTC),EnrollmentService.defaultRules());}
    private CourseOffering offering(long id,long course,int cap,OfferingStatus status,int start,int end){return new CourseOffering(id,1,course,cap,status,List.of(new TimeSlot(1,start,end)));}
    @BeforeEach void setup(){store=new InMemoryEnrollmentStore();store.putOffering(offering(1,11,1,OfferingStatus.PUBLISHED,1,2));store.putOffering(offering(2,12,2,OfferingStatus.PUBLISHED,2,3));store.putOffering(offering(3,11,2,OfferingStatus.PUBLISHED,4,5));}
    private void rejects(String code,Runnable action){assertEquals(code,assertThrows(BusinessException.class,action::run).code());}
    @Test void normalAndWithdrawAndReenroll(){var s=service(1,Role.STUDENT);assertTrue(s.enroll(1).active());assertFalse(s.withdraw(1).active());assertTrue(s.enroll(1).active());}
    @Test void duplicate(){var s=service(1,Role.STUDENT);s.enroll(1);rejects("DUPLICATE",()->s.enroll(1));}
    @Test void capacity(){service(1,Role.STUDENT).enroll(1);rejects("FULL",()->service(2,Role.STUDENT).enroll(1));assertEquals(1,store.inTransaction(t->t.activeCount(1)).intValue());}
    @Test void overlap(){var s=service(1,Role.STUDENT);s.enroll(1);rejects("TIME_CONFLICT",()->s.enroll(2));}
    @Test void sameCourse(){var s=service(1,Role.STUDENT);s.enroll(1);rejects("SAME_COURSE",()->s.enroll(3));}
    @Test void closed(){var s=service(1,Role.STUDENT);s.enroll(1);store.putOffering(offering(1,11,1,OfferingStatus.CLOSED,1,2));rejects("NOT_OPEN",()->s.withdraw(1));rejects("NOT_OPEN",()->service(2,Role.STUDENT).enroll(1));}
    @Test void notFound(){rejects("NOT_FOUND",()->service(1,Role.STUDENT).enroll(99));}
    @Test void forbidden(){rejects("FORBIDDEN",()->service(1,Role.TEACHER).enroll(1));}
    @Test void rollback(){assertThrows(IllegalStateException.class,()->store.inTransaction(t->{t.save(Enrollment.create(1,1,Instant.EPOCH));throw new IllegalStateException();}));assertEquals(0,store.inTransaction(t->t.activeCount(1)).intValue());}
    @Test void adjacentPeriods(){assertFalse(new TimeSlot(1,1,2).overlaps(new TimeSlot(1,3,4)));assertTrue(new TimeSlot(1,1,2).overlaps(new TimeSlot(1,2,4)));}
}
