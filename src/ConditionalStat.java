
public class ConditionalStat {

	public static void main(String[] args) 
	{
		
		int age = 2;
		
		if (age >= 18) 
		{
			System.out.println("Eligible to vote");
		}
		else if (age<=5)
		{
			System.out.println("Infant; Not Eligible to vote");
		}
		else
		{
			System.out.println("Not Eligible to vote");
		}
		
		System.out.println("program exited");
		
		
		
	}

}
