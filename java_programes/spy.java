package java_programes;
import java.util.*;

public class spy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		int p=1;
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
			{
				s+=i; 
				p*=i;
				
			}
		}
		//System.out.println(n+" "+s+" "+p);
		if(s==n && n==p)
		{
			System.out.println("Spy number");
		}
		else
		{
			System.out.println("not spy number");
		}

	}

}
