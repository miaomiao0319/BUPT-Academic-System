package edu.caams.domain.enrollment;
import edu.caams.domain.shared.BusinessException;
public final class DuplicateRule implements EnrollmentRule {
    public void validate(EnrollmentContext c) {if(c.existing().filter(Enrollment::active).isPresent())throw new BusinessException("DUPLICATE","已选择此教学班");}
}
