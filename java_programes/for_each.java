package java_programes;
import java.util.*;

public class for_each {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int []a= new int[10];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		
		for(int i=a.length-1;i>-1;i--)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		for(int i:a)
		{
			System.out.print(i+" ");
		}

	}

}
