package bean;

import javax.security.auth.Subject;

public class Test implements java.io.Serializable {
	private Student student;
	private String classNum;
	private Subject subject;
	private String school;
	private int no;
	private int point;
	
	// ===== getter =====
    public Student getStudent() {
        return student;
    }
    
    public String getclassNum() {
        return classNum;
    }
    
    public Subject getsubject() {
        return subject;
    }
    
    public String getschool() {
        return school;
    }
    
    public int getNo() {
        return no;
    }
    
    public int getPoint() {
        return point;
    }
    
    
    // ===== setter =====
    public void setStudent(Student student) {
        this.student=student;
    }
    
    public void setClassNum(String classNum) {
        this.classNum=classNum;
    }
    
    public void setSubject(Subject subject) {
        this.subject=subject;
    }
    
    public void setSchool(String school) {
        this.school=school;
    }
    
    public void setNo(int no) {
        this.no=no;
    }
    
    public void setPoint(int point) {
        this.point=point;
    }

}