package student;

public class Student {
	private int StuID;
	private String Stuname;
	private float percentage;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int stuID, String stuname, float percentage) {
		super();
		StuID = stuID;
		Stuname = stuname;
		this.percentage = percentage;
	}
	
	public String toString() {
		// TODO Auto-generated method stub
		return "\nStudnet ID : "+StuID+"\nStudent Name : "+Stuname+"\nStudent Percentage : "+percentage;
	}
	 public float getPercentage() {
	        return percentage;
	    }
	
	
	

}
