package Oops;

public class Calculation {
	
	// Example for different kinds of Methods
	
	int a;
	int b;
	
	// method does not take any params -- empty parameters
	void sum()
	{
		System.out.println("Sum of a & b is " + (a+b));
	}
	
	// method takes params

	void sum(int x, int y)
	{
		a=x;
		b=y;
		System.out.println("Sum of a & b is " + (a+b));
	}
	
	// method returns some value
	
	int ret_sum()
	{
		return(a+b);
	}
	
	// method return values and initialize
	int ini_ret_sum(int x, int y)
	{
		a=x;
		b=y;
		return (a+b);
	}

	public static void main(String[] args) 
	{
		Calculation cal=new Calculation();
//		cal.a=100;
//		cal.b=200;
		
//		cal.sum();

//		cal.sum(200,800);
		
//		int r=cal.ret_sum();
//		System.out.println("Sum of return value from method is " + r);

		int result=cal.ini_ret_sum(111, 222);
		System.out.println("Sum of return value from method is " + result);
		
		// When ever a method returns a value it needs to be stored in a variable and printed out separately
	}

}
