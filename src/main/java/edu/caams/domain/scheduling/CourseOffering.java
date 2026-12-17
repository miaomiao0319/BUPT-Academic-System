package edu.caams.domain.scheduling;
import java.util.List;
import java.util.Objects;
/** M0 只读快照：正式排课聚合由 C 扩充，不改动已审核字段。 */
public record CourseOffering(long id,long semesterId,long courseId,int capacity,OfferingStatus status,List<TimeSlot> slots) {
    public CourseOffering { if(id<=0||semesterId<=0||courseId<=0||capacity<=0)throw new IllegalArgumentException("Invalid offering");Objects.requireNonNull(status);slots=List.copyOf(slots); }
    public boolean isOpen() {return status==OfferingStatus.PUBLISHED&&!slots.isEmpty();}
}
