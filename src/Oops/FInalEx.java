package Oops;

class Test {
	
	final int a = 10;
	
	final void m1() {
		
		// a=20; // as its final cannot be changed 
		System.out.println(a);
	}
}

class Test1 extends Test{
		
	
	/*void m1() {  //not possible bcz m1 is final in Test class
		
		// a=20; // as its final cannot be changed 
		System.out.println("m is overriden");
	}*/
	
}

public class FInalEx {
	
	public static void main(String[] args) {
		

	}

}
