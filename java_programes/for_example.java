package java_programes;
import java.util.*;
public class for_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
	    int n2=sc.nextInt();
		
		for(;n1<=n2;)
		{
			int sum=0;
			int temp=n1;
			int digit=0;
		
		for(;n1!=0;)
		{
			digit=n1%10;
			int fact=1;
			for(int j=digit;j>0;j--)
			{
				fact=fact*j;
				
				
			}
			sum+=fact;
			n1=n1/10;
			
		}
		n1=temp;
		System.out.println(n1);
		}

	}

}
