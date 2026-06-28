package java_programes;

import java.util.*;

public class switch_example{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int ans=n1+n2;
		char yes='y';
		
		while(yes=='y')
		{   System.out.println("enter operator");
		    String s=sc.next();
			char operator=s.charAt(0);
			System.out.println("enter number");
			int n=sc.nextInt();
			switch(operator)
			{
			case '+':
			{ 
				ans=ans+n;
				break;
				
			}
			case '-':
			{ 
				ans=ans-n;
				break;
				
			}
			case '*':
			{ 
				ans=ans*n;
				break;
				
			}
			case '/':
			{ 
				ans=ans/n;
				break;	
			}
			}
			System.out.println("enter y to continue");
			yes=sc.next().charAt(0);
			if (yes!='y')
			{
				break;
			}
		}
		System.out.println(ans);
		

	}

}
