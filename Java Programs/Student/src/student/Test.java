package student;

public class Test {


	

	    public static void main(String[] args) {

	        Student s1[];
	        s1 = new Student[5];

	        s1[0] = new Student(101, "Vedant", 95.5f);
	        s1[1] = new Student(102, "Mayur", 78.5f);
	        s1[2] = new Student(103, "Shahu", 90.5f);
	        s1[3] = new Student(104, "Aaditya", 75.5f);
	        s1[4] = new Student(105, "Aashish", 88.5f);

	        for (int i = 0; i < s1.length; i++) {
	            System.out.println(s1[i]);
	        }

	        Course c1 = new Course(1, "Java", s1);

	        System.out.println("\nCourse Details:");
	        System.out.println(c1);
	        System.out.println("--------------------------------------------");
	        Course c2 = new Course(1, "Java", s1);

	        Student topper = c2.getTopper();

	        System.out.println("Topper Details:");
	        System.out.println(topper);
	    }
	}


