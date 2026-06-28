package java_programes;
import java.util.*;
public class while_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			int k1;
			for(k1=1;k1<=i;k1++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=n-(i*2);j++)
			{
				
				System.out.print(j);
			}
			
			
			System.out.println();
		}

	}

}
