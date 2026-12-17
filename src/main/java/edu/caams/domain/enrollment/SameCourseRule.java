package edu.caams.domain.enrollment;
import edu.caams.domain.shared.BusinessException;
public final class SameCourseRule implements EnrollmentRule {
    public void validate(EnrollmentContext c) {if(c.activeOfferings().stream().anyMatch(o->o.semesterId()==c.target().semesterId()&&o.courseId()==c.target().courseId()))throw new BusinessException("SAME_COURSE","本学期已选此课程");}
}
