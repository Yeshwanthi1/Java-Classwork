package java_programes;
import java.util.*;

public class Factrecurse {
	public int fact(int n)
	{
		if(n!=1)
		{
			n=n*fact(n-1);
		}
		else
		{
			return 1;
		}
		return n;
		
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Factrecurse f=new Factrecurse();
		System.out.println(f.fact(n));
		
	}

}
