package demoo;

import jdk.jfr.Percentage;

public class Student {

	private int studentid;
	private String name;
	private String city;
	private int percentage;
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(int studentid, String name, String city, int percentage) {
		super();
		this.studentid = studentid;
		this.name = name;
		this.city = city;
		this.percentage = percentage;
	}

	@Override
	public String toString() {
		return "Student [studentid=" + studentid + ", name=" + name + ", city=" + city + ", percentage=" + percentage
				+ "]";
	}

	@Override
	public int hashCode() {
		int per=0;
		if(percentage>90 && percentage<=100)
			per=10;
		else if(percentage>70 && percentage<=90)
			per=20;
		else if(percentage>50 && percentage<=70)
			per=30;
		else
			per=40;
		
		return per;
	}

	@Override
	public boolean equals(Object obj) {
		boolean flag=false;
		if(obj instanceof Student)
		{
			Student std=(Student)obj;
			if(this.percentage==std.percentage)
			{
				return true;
			}
			
		}
		return flag;
		
	}
	
	
}
