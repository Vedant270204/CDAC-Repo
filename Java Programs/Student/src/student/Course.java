package student;

public class Course {
	private int CourseID;
	private String CourseName;
	private Student arr[];
	public Course() {	
		super();
	}	
		public Course(int courseID, String courseName, Student[] arr) {
			super();
			CourseID = courseID;
			CourseName = courseName;
			this.arr = arr;
		}
	
	public String toString() {
		// TODO Auto-generated method stub
		return "\nCourse ID : "+CourseID+"\nCourse Name : "+CourseName;
		
	}
	public Student getTopper() {

        Student topper = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i].getPercentage() > topper.getPercentage()) {
                topper = arr[i];
            }
        }

        return topper;
    }
	

		
	
	

}
