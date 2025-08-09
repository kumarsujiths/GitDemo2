package Oops;

interface ABC{
	int a=10;
	void display();	
}

interface BCD{	
	int b=20;
	void show();
}

public class MultipeInhusingInterfaces  implements ABC,BCD {
	public void display()
	{
		System.out.println("Inherited from interface ABC " + a);
	}
	
	public void show()
	{
		System.out.println("Inherited from interface BCD " + b);
	}

	public static void main(String[] args) {
		
		MultipeInhusingInterfaces obj=new MultipeInhusingInterfaces();
		
		obj.display();
		obj.show();
	
		
	}
}
