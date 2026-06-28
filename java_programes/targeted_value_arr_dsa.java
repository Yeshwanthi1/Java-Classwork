package java_programes;
import java.util.*;

public class targeted_value_arr_dsa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		int target=sc.nextInt();
		boolean bool=false;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
			{
				bool=true;
				break;
			}
				
			}
		System.out.println(bool?"found":"not found");
		
		

	}

}
