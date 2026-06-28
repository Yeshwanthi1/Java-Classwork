package java_programes;
import java.util.*;

public class Neon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=n*n;
		int s=0;
		int temp=n;
		while(k!=0)
		{
			int d=k%10;
			s+=d;
			k=k/10;
		}
		if(s==temp)
		{
			System.out.println("Neon number");
		}
		else
		{
			System.out.println("Not Neon number");
		}

	}

}
