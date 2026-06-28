package java_programes;
import java.util.*;

public class repeted_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]=new int[10];
		//int b[]=new int[10];
		//int k=0;
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++)
		{
			int c=0;
			for(int j=0;j<a.length;j++)
			{
				if (a[i]==a[j])
					c++;
			}
			System.out.println(a[i]+" "+c);
			
		}
		
		
		

	}

}
