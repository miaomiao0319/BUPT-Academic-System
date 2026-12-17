package edu.caams.domain.enrollment;
import java.time.Instant;
import java.util.Objects;
public record Enrollment(long studentId,long offeringId,EnrollmentStatus status,Instant enrolledAt) {
    public Enrollment { if(studentId<=0||offeringId<=0)throw new IllegalArgumentException("Invalid id");Objects.requireNonNull(status);Objects.requireNonNull(enrolledAt); }
    public static Enrollment create(long studentId,long offeringId,Instant now) {return new Enrollment(studentId,offeringId,EnrollmentStatus.ENROLLED,now);}
    public boolean active(){return status==EnrollmentStatus.ENROLLED;}
    public Enrollment reactivate(Instant now){if(active())throw new IllegalStateException("already enrolled");return create(studentId,offeringId,now);}
    public Enrollment withdraw(){return new Enrollment(studentId,offeringId,EnrollmentStatus.WITHDRAWN,enrolledAt);}
}
