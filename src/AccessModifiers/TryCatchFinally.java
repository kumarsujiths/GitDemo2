package AccessModifiers;

public class TryCatchFinally {

	public static void main(String[] args) {
		
		int[] a = new int[4];
		try {
			a[510]=100;   // ArrayIndexOutOfBoundsException -- Unchecked Exception
		}
		catch (NumberFormatException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Inside finally Block");
		}
		

	}

}
