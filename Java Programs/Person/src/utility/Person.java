package utility;

import java.io.Serializable;

public class Person implements Serializable{
	  String name;
	  Date bdate;
	 
	  public Person() {
		super();

	  }

	  public Person(String name, Date bdate) {
		super();
		this.name = name;
		this.bdate = bdate;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public Date getBdate() {
		  return bdate;
	  }

	  public void setBdate(Date bdate) {
		  this.bdate = bdate;
	  } 

	  public void display()
	  {
		  bdate.display();
		  System.out.println("Name : "+name);
		  System.out.println("Birth Date :"+bdate);
		  
	  }

	  @Override
	  public String toString() {
		return  bdate.toString() + "\nPerson name : " + name + "\n bdate= " + bdate ;
	  }
	  
			  
	  
	  
}
