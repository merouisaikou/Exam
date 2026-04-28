package bean;

import java.util.HashMap;
import java.util.Map;

public class TestListSubject implements java.io.Serializable {
	public class TestListStudent implements java.io.Serializable {
		private String studentNo;
		private String studentName;
		private String classNum;
		private int entYear;
		private Map<Integer, Integer> point;
		
		// ===== getter =====
		
		public String getStudentNo() {
	        return studentNo;
	    }
		
		public String getStudentName() {
	        return studentName;
	    }
		
		public String getClassNum() {
	        return classNum;
	    }
		
	    public int getEntYear() {
	        return entYear;
	    }
	    
	    public Map<Integer, Integer> getPoint() {
	        return point;
	    }
	    
	    // ===== setter =====
	    
	    public void setStudentNo(String studentNo) {
	        this.studentNo = studentNo;
	    }
	    
	    public void setStudentName(String studentName) {
	        this.studentName = studentName;
	    }
	    
	    public void setClassNum(String classNum) {
	        this.classNum = classNum;
	    }
	    
	    public void setEntYear(int entYear) {
	        this.entYear = entYear;
	    }
	    
	    public void setPoint(Map<Integer,Integer> point) {
	    	this.point = point;
	    }
	    
	    //===== key指定取得 (UML指定) =====
	    
	    public String getPoint(int key) {
	    	if (point == null) {
	    		return null;
	    	}
	    	
	    	Integer value = point.get(key);
	    	if(value == null) {
	    		return null;
	    	}
	    	return String.valueOf(value);
	    }
	    
	    //===== key指定登録(UML指定) =====
	    
	    public void putPoint(int key, int value) {
	    	if (point == null) {
	    		point = new HashMap<>();
	    	}
	    	point.put(key, value);
	     }
	 }
}