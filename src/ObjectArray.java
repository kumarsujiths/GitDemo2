
public class ObjectArray {

	public static void main(String[] args) {
		
//		Object a[]=new Object[10];
//		a[0]=1;
//		a[1]="welcome";
//		a[2]=10.112;
//		a[3]='S';
//		a[4]=true;
		
//		Object a[]= {10, "welcome",'O',true, false,34.6666};
//		
//		for (Object i:a) {
//			System.out.println(i);
//		}
		
		Object b[][]= {{0,"First"},{'C',true},{3,6.555}}; // 2 Dimensional object
		
		for (Object i[]:b)
		{
			for (Object j:i)
			{
				System.out.print(j+"   ");
			}
			System.out.println();
		}
	
	}
}
