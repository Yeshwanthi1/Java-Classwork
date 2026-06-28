package java_programes;
import java.util.*;

public class armstrong_continue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		int digit=0;
		while(n!=0)
		{
			digit=n%10;
			sum=sum+(digit*digit*digit);
			n=n/10;
			if(n/10!=0)
			{
				continue;
			}
			
			
		}
		if(sum==temp)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("NOt armstrong");
		}
		

	}

}
