package java_programes;
import java.util.*;

public class armstrongrec {
	public int armstrong(int n,int s)
	{
		//System.out.println(n+" "+s);
		if(n!=0)
		{
			int d=n%10;
			s+=d*d*d;
		    armstrong(n/10,s);	
		}
		else
		{
			return 1;
		}
		//System.out.println(n+" "+s);
		return n;
		
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		armstrongrec a= new armstrongrec();
		
		
		int k=a.armstrong(n,0);
		System.out.println(k);
		if(k==n)
{
	System.out.println("Armstrong");
}
else
{
	System.out.println("not Armstrong");
	
}
		
	}

}
