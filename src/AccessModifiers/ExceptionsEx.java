package AccessModifiers;

public class ExceptionsEx {

	public static void main(String[] args) {
		
		System.out.println("Started");
		
//		try{
//			Thread.sleep(4000); // InterruptedException -- Checked Exceptions
//		}
//		catch(InterruptedException e) {
//			System.out.println(e.getMessage());
//		}
		
		int i=0;
		
		try {
			System.out.println(i/0); // ArithmeticException -- Unchecked Exceptions
		}
		catch(ArithmeticException e)
		{
			System.out.println(e.getMessage());
		}
		
		String s=null;
		
		try {
			System.out.println(s.length()); // NullPointerException -- Unchecked Exception
		}
		catch (NullPointerException e)
		{
			System.out.println(e.getMessage());
		}
		
		String st="abcde";
		try {
			int bi=Integer.parseInt(st); //NumberFormatException - Unchecked Exception
		}
		catch (NumberFormatException e)
		{
			System.out.println(e.getMessage());
		}
		
		int[] a = new int[4];
		try {
			a[510]=100;   // ArrayIndexOutOfBoundsException -- Unchecked Exception
		}
		catch (Exception e) //Here we can use Exception instead of ArrayIndexOutOfBoundsException and still handle exception
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("Stopped");

		
	}

}
