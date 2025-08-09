package Oops;

class A
{
	int a;
	int b;
	
	public void display()
	{
		System.out.println("Inside Class A - Display method " + (a+b));
	}
}

class B extends A
{
	int x;
	int y;
	
	public void show()
	{
		System.out.println("Inside Class B - Show method " + (x+y));
	}
}


public class InheritanceEx {

	public static void main(String[] args) {
		
		A aobj= new A();
		aobj.a=100;
		aobj.b=200;
		aobj.display();
		
		B bobj = new B();
		bobj.x=10;
		bobj.y=20;
		bobj.show();
		
		bobj.a=1000;
		bobj.b=2000;
		bobj.display();
		
		
		
	}

}
