package edu.caams.domain.enrollment;
import edu.caams.domain.shared.BusinessException;
public final class TimeConflictRule implements EnrollmentRule {
    public void validate(EnrollmentContext c) {if(c.activeOfferings().stream().filter(o->o.semesterId()==c.target().semesterId()).flatMap(o->o.slots().stream()).anyMatch(s->c.target().slots().stream().anyMatch(s::overlaps)))throw new BusinessException("TIME_CONFLICT","与已有课程时间冲突");}
}
