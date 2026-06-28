package java_programes;
import java.util.*;


public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		int temp=n;
		while(n!=0)
		{
			int d=n%10;
			s+=(d*d*d);
			n=n/10;
		}
		if(s==temp)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not Armstrong");
		}

	}

}
