
public class SwitchCaseEx {
	
	public static void main(String[] args)
	{
		
		int day=9;
		
		switch (day%7)
		{
		case 1: System.out.println("SATURDAY , HOLIDAY"); break;
		case 2: System.out.println("SUNDAY, HOLIDAY"); break;
		default: System.out.println("WORKING DAY"); //NO NEED OF BREAK as there is no code to execute after this
		
		}
		
		
	}

}
