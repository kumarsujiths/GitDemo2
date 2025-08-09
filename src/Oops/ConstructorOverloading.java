package Oops;

public class ConstructorOverloading {
	
	int a=0;
	int b=0;
	double c=0;
	
	ConstructorOverloading()
	{
		a=10;
		b=20;
		c=30.5;
		System.out.println("Inside Default constructor");
		
	}
	
	ConstructorOverloading(int x, int y)
	{
		a=x;
		b=y;
		System.out.println("Inside int values passed constructor");
	}
	
	ConstructorOverloading(int x, double y)
	{
		a=x;
		c=y;
		System.out.println("Inside int & double values passed constructor");
	}
	
	ConstructorOverloading(int x, int y, double z)
	{
		a=x;
		b=y;
		c=z;
		System.out.println("Inside three values passed constructor");
	}
	ConstructorOverloading(int x, double y, int z)
	{
		a=x;
		c=y;
		b=z;
		System.out.println("Inside three values passed constructor in different order");

	}

	
	void display()
	{
		System.out.println("Parameter Value of a is " + a);
		System.out.println("Parameter Value of b is " + b);
		System.out.println("Parameter Value of c is " + c);
		
	}

	public static void main(String[] args) 
	{
		ConstructorOverloading co=new ConstructorOverloading();
		co.display();
		
		ConstructorOverloading co1=new ConstructorOverloading(100,300);
		co1.display();
		
		ConstructorOverloading co2=new ConstructorOverloading(200,400.55);
		co2.display();
		
		ConstructorOverloading co3= new ConstructorOverloading(100,200,300.55);
		co3.display();
		
		ConstructorOverloading co4= new ConstructorOverloading(1000, 3000.777, 2000);
		co4.display();
	

	}

}
