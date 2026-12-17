package edu.caams.domain.enrollment;
import edu.caams.domain.scheduling.CourseOffering;
import java.util.*;
/** 所有值来自同一事务的只读快照。 */
public record EnrollmentContext(CourseOffering target,Optional<Enrollment> existing,List<CourseOffering> activeOfferings,int activeCount) {
    public EnrollmentContext {Objects.requireNonNull(target);Objects.requireNonNull(existing);activeOfferings=List.copyOf(activeOfferings);if(activeCount<0)throw new IllegalArgumentException("count");}
}
