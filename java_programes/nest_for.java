package java_programes;

import java.util.Scanner;

public class nest_for {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		for(;n1<=n2;)
		{
			int sum=0;
			int temp=n1;
			for(;n1!=0;)
			{
				int digit=n1%10;
				sum=sum+(digit*digit*digit);
				n1=n1/10;
				
			}
			n1=temp;
			if(sum==temp)
			{
				System.out.println(temp);
			}
			
			
			n1++;
		}

	}

}
