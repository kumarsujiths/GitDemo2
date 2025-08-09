package Oops;

public class Employee 
{
	int empid;
	String empname;
	int salary;
	int deptno;
	
//	Employee(int id, String name, int sal, int dno)
//	{
//		empid=id;
//		empname=name;
//		salary=sal;
//		deptno=dno;
//	}
	
	void setData(int id, String name, int sal, int dno)
	{
		empid=id;
		empname=name;
		salary=sal;
		deptno=dno;
	}
	
	void display()
	{
		System.out.println("Employee ID: " + empid);
		System.out.println("Employee Name: ".concat(empname));
		System.out.println("Salary of Employee: " + salary);
		System.out.println("Department No. of Employee: " + deptno);
	}
	
	public static void main (String[] args)
	{
		//Initiating values to class variables using object (Directly) 
		/*Employee emp1 = new Employee(); // First employee
		emp1.empid = 12345;
		emp1.empname = "Mr. SS";
		emp1.salary = 123334;
		emp1.deptno = 10;
		emp1.display();
		
		Employee emp2 = new Employee(); // Second employee
		emp2.empid = 78997;
		emp2.empname = "Mr. AA";
		emp2.salary = 435345;
		emp2.deptno = 11;
		emp2.display();*/
		
		// Initiating class variables using constructor
		
//		Employee emp1 = new Employee(1111,"Mr. ASE", 330300, 10);
//		emp1.display();
		
		// Initiating class variables using method
		
		Employee emp1=new Employee();
		
		emp1.setData(111, "MR. SSS", 123453, 20);
		emp1.display();
		
		
		
	}
}
