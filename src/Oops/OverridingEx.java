package Oops;

class Bank{
	
	int getRateOfInterest()
	{
		return 0;
	}
}

class SBI extends Bank{
	int getRateOfInterest()
	{
		return 10;
	}
}

class ICICI extends Bank{
	int getRateOfInterest()
	{
		return 15;
	}
}

class AXIS extends Bank{
	int getRateOfInterest()
	{
		return 20;
	}
}

public class OverridingEx {

	public static void main(String[] args) {
		
		Bank bnk= new Bank();
		System.out.println("Rate of Interest of Bank Parent Class is " + bnk.getRateOfInterest());

		
		SBI sbiobj = new SBI();
		System.out.println("Rate of Interest of SBI is " + sbiobj.getRateOfInterest());
		
		ICICI icobj = new ICICI();
		System.out.println("Rate of Interest of SBI is " + icobj.getRateOfInterest());

		AXIS axobj = new AXIS();
		System.out.println("Rate of Interest of SBI is " + axobj.getRateOfInterest());
		
	}
}
