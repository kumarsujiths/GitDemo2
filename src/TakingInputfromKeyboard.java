import java.util.Scanner;

public class TakingInputfromKeyboard {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		//Numeric
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		System.out.println("Given number is: "+a);
		
		//Numeric
		System.out.println("Enter a name:");
		String name = sc.next();
		System.out.println("Given name is: "+name);
		
	

	}
}
