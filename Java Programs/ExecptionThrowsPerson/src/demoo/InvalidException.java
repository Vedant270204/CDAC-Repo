package demoo;

public class InvalidException extends Exception {

	String msg;
	
	public void Message()
	{
		msg="password must be in between 6 to 12 letters and first letter must be capital";
	}
	
	public String setMessage()
	{
		return msg;
	}
	public String toString()
	{
		return msg;
		
	}
	
}
