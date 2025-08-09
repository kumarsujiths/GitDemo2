package Oops;


class MainOverride{
	
	static void main(String b[])
	{
		System.out.println("Print inside main overridden");
	}
}

public class MainOverload extends MainOverride {
	int a;
	int b;
	
	void main(int a, int b) { //main over method to take values
		this.a=a;
		this.b=b;
	}
	
	void main() // main method to display
	{
		System.out.println("Value of A is "+ a);
		System.out.println("Value of B is "+ b);
	}
	

	public static void main(String[] args) {
		
		MainOverload mo=new MainOverload();
		
		mo.main(100, 200);
		mo.main();
		

	}
}
