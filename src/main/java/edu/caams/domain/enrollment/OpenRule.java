package edu.caams.domain.enrollment;
import edu.caams.domain.shared.BusinessException;
public final class OpenRule implements EnrollmentRule {
    public void validate(EnrollmentContext c) {if(!c.target().isOpen())throw new BusinessException("NOT_OPEN","教学班未开放选课");}
}
