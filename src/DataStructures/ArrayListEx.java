package DataStructures;

import java.util.ArrayList;

public class ArrayListEx {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		
		al.add("All");
		al.add(200);
		al.add("inside");
		al.add("Array list");
	
		System.out.println(al.size());
		
		//inserting values in between; position starts from 0
		
		al.add(1,12345); 
		al.add(3,"Joined");
		
		System.out.println(al.size());
		
		System.out.println("Elements of array list are: "+ al);
		
		al.remove("All");
		System.out.println("Elements of array list are: "+ al);
		
		al.remove(1);
		System.out.println("Elements of array list are: "+ al);


		
		

		
		

	}

}
