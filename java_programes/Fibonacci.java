package java_programes;
import java.util.*;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i=0;
		int j=1;
		System.out.print(i+" "+j+" ");
		int temp=i+j;
		for(int k=0;k<n-2;k++)
		{
			System.out.print(temp+" ");
			i=j;
			j=temp;
			temp=i+j;
		}

	}

}
