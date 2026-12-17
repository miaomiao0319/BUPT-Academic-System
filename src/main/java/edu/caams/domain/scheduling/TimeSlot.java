package edu.caams.domain.scheduling;
public record TimeSlot(int weekday,int startPeriod,int endPeriod) {
    public TimeSlot { if(weekday<1||weekday>7||startPeriod<1||endPeriod>12||startPeriod>endPeriod) throw new IllegalArgumentException("Invalid slot"); }
    public boolean overlaps(TimeSlot other) { return weekday==other.weekday && startPeriod<=other.endPeriod && other.startPeriod<=endPeriod; }
}
