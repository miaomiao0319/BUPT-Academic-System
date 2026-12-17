package edu.caams.application.enrollment;
import edu.caams.application.auth.SessionContext;
import edu.caams.domain.account.Role;
import edu.caams.domain.enrollment.*;
import edu.caams.domain.shared.BusinessException;
import java.time.Clock;
import java.util.List;
public final class EnrollmentService {
    private final EnrollmentStore store;
    private final SessionContext session;
    private final Clock clock;
    private final List<EnrollmentRule> rules;
    public EnrollmentService(EnrollmentStore store,SessionContext session,Clock clock,List<EnrollmentRule> rules){this.store=store;this.session=session;this.clock=clock;this.rules=List.copyOf(rules);}
    public static List<EnrollmentRule> defaultRules(){return List.of(new OpenRule(),new DuplicateRule(),new SameCourseRule(),new CapacityRule(),new TimeConflictRule());}
    public Enrollment enroll(long offeringId){
        session.require(Role.STUDENT); long studentId=session.actorId();
        return store.inTransaction(tx->{
            var target=tx.findOffering(offeringId).orElseThrow(()->new BusinessException("NOT_FOUND","教学班不存在"));
            var existing=tx.find(studentId,offeringId);
            var context=new EnrollmentContext(target,existing,tx.activeOfferings(studentId,target.semesterId()),tx.activeCount(offeringId));
            for(var rule:rules)rule.validate(context);
            var enrollment=existing.map(e->e.reactivate(clock.instant())).orElseGet(()->Enrollment.create(studentId,offeringId,clock.instant()));
            tx.save(enrollment);return enrollment;
        });
    }
    public Enrollment withdraw(long offeringId){
        session.require(Role.STUDENT);long studentId=session.actorId();
        return store.inTransaction(tx->{
            var target=tx.findOffering(offeringId).orElseThrow(()->new BusinessException("NOT_FOUND","教学班不存在"));
            if(!target.isOpen())throw new BusinessException("NOT_OPEN","当前不可退课");
            var old=tx.find(studentId,offeringId).filter(Enrollment::active).orElseThrow(()->new BusinessException("NOT_ENROLLED","没有有效选课记录"));
            var result=old.withdraw();tx.save(result);return result;
        });
    }
}
