package edu.caams.domain.student;
import edu.caams.domain.shared.BusinessException;
public record Student(long id, String studentNo, String name, String major, String className) {
    public Student {
        if(id < 0) throw new IllegalArgumentException("id");
        studentNo=required(studentNo,32,"学号"); name=required(name,80,"姓名");
        major=required(major,80,"专业"); className=required(className,80,"班级");
    }
    private static String required(String value,int max,String field) {
        if(value==null || value.isBlank() || value.trim().length()>max) throw new BusinessException("INVALID_INPUT",field+"必填且长度不超过"+max);
        return value.trim();
    }
    public Student withDetails(String name,String major,String className) { return new Student(id,studentNo,name,major,className); }
}
