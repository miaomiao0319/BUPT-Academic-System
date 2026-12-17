package edu.caams.domain.enrollment;
import edu.caams.domain.scheduling.CourseOffering;
import java.util.*;
import java.util.function.Function;
public interface EnrollmentStore {
    <T> T inTransaction(Function<Tx,T> action);
    interface Tx {
        Optional<CourseOffering> findOffering(long id);
        Optional<Enrollment> find(long studentId,long offeringId);
        List<CourseOffering> activeOfferings(long studentId,long semesterId);
        int activeCount(long offeringId);
        void save(Enrollment enrollment);
    }
}
