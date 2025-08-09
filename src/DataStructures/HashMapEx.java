package DataStructures;

import java.util.HashMap;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		//adding key pairs to the hash map
		hm.put(101, "ITs ME");
		hm.put(102, "Again Me");
		hm.put(103, "ITs Again Me");
		
		System.out.println(hm); // to print all the values as a set
		
		
		for(Map.Entry m:hm.entrySet())  // To access or print based on key and value
		{
			System.out.println(m.getKey()+"  "+ m.getValue());
		}
		
		hm.remove(101); //remove based on key
		System.out.println(hm); // to print all the values as a set
		
		System.out.println(hm); // to print all the values as a set

		

	}

}
