package java_programes;
import java.util.*;
public class Strong {
	int fact(int n)
	{
		int res=1;
		for(int i=1;i<=n;i++)
		{
			res*=i;
			
		}
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Strong a=new Strong();
		int n=sc.nextInt();
		int s=0;
		int temp=n;
		while(n!=0)
		{
			int d=n%10;
			s+=a.fact(d);
			n=n/10;
		}
		if(temp==s)
		System.out.println("Strong");
		else
			System.out.println("not strong");

	}

}
