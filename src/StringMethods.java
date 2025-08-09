
public class StringMethods {

	public static void main(String[] args) {
		
		String s= "This is the first string";
		
		System.out.println(s.length()); //No. of char in string s
		
		//concatination
		
		String s1="Welcome to";
		String s2=" Strings Methods";
		
		System.out.println(s1+s2);
		
		System.out.println(s1.concat(s2)); // using concat method
		System.out.println("concatination" + " from println");
		System.out.println("concatination".concat(" from method in println"));
		
		//equals -- comparing two strings -- o/p is boolean
		
		String e1="Welcome";
		String e2="WELcome"; 
		
		System.out.println(e1);
		
		System.out.println(e1.equals(e2)); // It is case-sensitive
		System.out.println(e1.equalsIgnoreCase(e2)); // To Ignore case sensitive and match the string
		
		//contains
		
		System.out.println(e1.contains("come")); //true
		System.out.println(e1.contains("abc")); // false

		//Substring -- substring(starting index, ending index)
			
		// 0 1 2 3 4 5 6  --->starting index
		// W E L C O M E
		// 1 2 3 4 5 6 7  ----> ending index
		
		System.out.println(e1.substring(0,3)); // Wel
		System.out.println(e1.substring(3,6)); // com
		System.out.println(s.substring(0,13)); // This is the f
		
		//replace -- for changes to be effective it needs to be assigned to required string
		
		System.out.println(e1.replace('e', 'A')); // WAlcomA
		System.out.println(e1);
		System.out.println(e1.replace("el", "AM")); // WAMcome
		System.out.println(e1.replace("EL", "AM")); // WAMcome


		
		
		
	}
}
