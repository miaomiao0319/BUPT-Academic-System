package edu.caams.domain.enrollment;
import edu.caams.domain.shared.BusinessException;
public final class CapacityRule implements EnrollmentRule {
    public void validate(EnrollmentContext c) {if(c.activeCount()>=c.target().capacity())throw new BusinessException("FULL","教学班已满");}
}
