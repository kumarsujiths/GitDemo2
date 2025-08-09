package Oops;

public class StaticExample 
{
	int a=10;
	static int b;
	
	static void m1() // Static method can access only static variable in order to access non-static call obj is required
	{
		System.out.println("Inside m1 method static"+ b); // does not support 'a' variable
	}
	
	void m2()
	{
		System.out.println("Inside non-static method");
	}
	
	void m3() //Non-static method can access everything directly
	{
		a=200;
		b=300;
		m1();
		m2();		
	}

	public static void main(String[] args)   //static method
	{ 
		//static method can access static variables and methods without creation of objects
		
		b=100;
		System.out.println("Value of static variable b is " + b);
		
		m1();
		b=200;
		System.out.println("Value of static variable b is " + b);
		
		//a=200; //not accessible - as its non-static variable
		//m2();  //not accessible - as its non-static method
		
		//Static method (main) accessing non static variable and method -- needs object
		StaticExample se=new StaticExample();
		se.a=200;
		System.out.println("Value of static variable a is " + se.a);

		se.m2();
		
		se.m3();
		
		StaticExample.m1(); // Different way to call static methods using class name
		
		int c= StaticExample.b; // Different way to call static variable using class name
		
		System.out.println(c);


	}

}
