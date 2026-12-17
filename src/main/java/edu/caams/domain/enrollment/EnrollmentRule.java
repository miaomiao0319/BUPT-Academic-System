package edu.caams.domain.enrollment;
@FunctionalInterface
public interface EnrollmentRule { void validate(EnrollmentContext context); }
