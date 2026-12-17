package edu.caams.infrastructure.persistence.memory;
import edu.caams.domain.enrollment.*;
import edu.caams.domain.scheduling.CourseOffering;
import java.util.*;
import java.util.function.Function;
/** 教学/测试适配器。拷贝写事务，成功才提交；不用于正式持久化。 */
public final class InMemoryEnrollmentStore implements EnrollmentStore {
    private record Key(long studentId,long offeringId){}
    private final Map<Long,CourseOffering> offerings=new HashMap<>();
    private Map<Key,Enrollment> records=new HashMap<>();
    public synchronized void putOffering(CourseOffering offering){offerings.put(offering.id(),offering);}
    public synchronized <T> T inTransaction(Function<Tx,T> action){
        Map<Key,Enrollment> work=new HashMap<>(records);
        Tx tx=new Tx(){
            public Optional<CourseOffering> findOffering(long id){return Optional.ofNullable(offerings.get(id));}
            public Optional<Enrollment> find(long s,long o){return Optional.ofNullable(work.get(new Key(s,o)));}
            public List<CourseOffering> activeOfferings(long s,long semester){return work.values().stream().filter(e->e.studentId()==s&&e.active()).map(e->offerings.get(e.offeringId())).filter(Objects::nonNull).filter(o->o.semesterId()==semester).toList();}
            public int activeCount(long o){return (int)work.values().stream().filter(e->e.offeringId()==o&&e.active()).count();}
            public void save(Enrollment e){work.put(new Key(e.studentId(),e.offeringId()),e);}
        };
        T result=action.apply(tx); records=new HashMap<>(work);return result;
    }
}
