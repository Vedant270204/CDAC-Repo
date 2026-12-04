package main;

import java.util.Set;
import java.util.TreeSet;

public class ComparatorSalary {

	public static void main(String[] args) {
		
		Set<Emp> e = new TreeSet<>((o1, o2)->{
			int diff = 0;
			diff = (int) (o1.getSalary() - o2.getSalary());
			if(diff == 0) {
				diff = o1.compareTo(o2);
			}
			return diff;
		});
		e.add(new Emp(101,"Vedant",55000.50f,1));
		e.add(new Emp(102,"Myaur",65000.50f,1));
		e.add(new Emp(103,"Yash",59000.70f,2));
		e.add(new Emp(104,"Yash",15000.58f,4));
		e.add(new Emp(105,"Vihan",33000.52f,4));
		e.add(new Emp(106,"Varad",33000.52f,2));
		e.add(new Emp(107,"Varad",35000.50f,2));
		e.add(new Emp(108,"Virat",98000.18f,1));
		
		for(Emp Employee:e)
		{
			System.out.println(Employee);
		}
	}
	
	


}
