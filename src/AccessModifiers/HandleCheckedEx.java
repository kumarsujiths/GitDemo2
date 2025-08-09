package AccessModifiers;

public class HandleCheckedEx {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("program is started");
		System.out.println("program is in progress");
		
//		try{
//			Thread.sleep(4000); // InterruptedException -- Checked Exceptions
//		}
//		catch(InterruptedException e) {
//			e.printStackTrace();}
		
		Thread.sleep(4000);
		
		System.out.println("program is completed");
		System.out.println("program is exited");

	}

}
