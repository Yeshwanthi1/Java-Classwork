package java_programes;
import java.util.*;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int c=0;
		for(int i=1;i<=n/2;i++)
		{
			if(n%i==0)
				c++;
		}
		if (c<=2)
		{
			System.out.println("prime");
		}
		else
		{
			System.out.println("no prime");
		}
		

	}

}
