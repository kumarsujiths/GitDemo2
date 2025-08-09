package Oops;

public class MethodOverloading 
{
	int a; 
	int b;
	
	void sum()
	{
		a=10;
		b=20;
		System.out.println(a+b);
	}
	
	void sum (int x, int y)
	{
		a=x;
		b=y;
		System.out.println(a+b);
	}
	
	double sum (int y, double x)
	{
		return (x+y);
	}
	

	public static void main(String[] args) {
		
		MethodOverloading mo= new MethodOverloading();
		
		mo.sum();
		mo.sum(12,12);
		double ab=mo.sum(12, 1210.12);
		System.out.println(ab);
		
		


	}

}
