import java.time.LocalDate;
import java.time.Period;

public class DateCompare {

	

	public static void main(String[] args) {
		LocalDate d1= LocalDate.of(2020, 3, 19);
		LocalDate d2= LocalDate.now();
		Period p1= Period.between(d1,d2);
		
		try {
			int diff=p1.getYears();
			if(diff>18)
			{
				System.out.println("Valid Date");
			}else
			{
				
				throw new Exception("invalid differance");
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("diff must be 18 years plus");
		}
		
	}

}
