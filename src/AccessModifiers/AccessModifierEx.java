package AccessModifiers;

class A{
	
	static int i=20;
	
	public static void m1()
	{
		System.out.println(i);
	}
}

public class AccessModifierEx {

	public static void main(String[] args) {
				
		A.m1();
		
	}

}
