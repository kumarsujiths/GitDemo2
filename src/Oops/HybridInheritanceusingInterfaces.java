package Oops;

interface head{
	int a=100;
	int b=200;
	void head_b1_m1();
	void head_b2_m2();
}

interface b1 extends head{ // extends the head to b1
	void b1_m1();
}

interface b2 { // extends the head to b2
	void b2_m2();
	void head_b2_m2();
}

public class HybridInheritanceusingInterfaces implements b1, b2{  //class implementing head, b1 and b2

	public void head_b1_m1()
	{
		System.out.println("Calling the Head in B1");
	}
	
	public void head_b2_m2()
	{
		System.out.println("Calling the Head in B2");
	}

	
	public void b1_m1()
	{
		System.out.println("Calling the B1");
	}
	
	public void b2_m2()
	{
		System.out.println("Calling the B2");
	}
	
	public static void main(String args[])
	{
		
		HybridInheritanceusingInterfaces hii=new HybridInheritanceusingInterfaces();
		
		System.out.println("Calling variable in head "+ a);
		System.out.println("Calling variable in head "+ b);

		hii.head_b1_m1();
		hii.head_b2_m2();
		hii.b1_m1();
		hii.b2_m2();
		
		
	}
	
	
}
