package Oops;


interface TestInt{
	
	int a=10; // by default variable is static and final
	
	void display(); // abstract method

}

public class InterfaceEx implements TestInt{
	
	public void display() {
		System.out.println(a);
	}

	public static void main(String[] args) {
		
		TestInt testobj = new InterfaceEx();
		testobj.display();
		

	}

}
