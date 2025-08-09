
public class Operators {

	public static void main(String[] args) 
	{
		int a=10;
		int b=20;
		
		//Arithmetic operators
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);

		//Relational operators (Always return Boolean values true/false)

		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a!=b);
		System.out.println(a==b);

		//Logical operators (Always return Boolean values true/false)
		
		boolean x=true;
		boolean y=false;
		
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);

		//Incremental Decrement and Assignment operators
		
		int c=100;
		int d;

//		c*=3; //c=c*3
//		c/=3; //c=c/3
//		c%=3; //c=c%3
		c++;
		c--;
		System.out.println(c);
		d=c;
		System.out.println(d);

		
	}

}
