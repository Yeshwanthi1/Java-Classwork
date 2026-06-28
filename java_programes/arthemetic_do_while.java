package java_programes;
import java.util.*;

public class arthemetic_do_while {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		char option;
		
		do {
		char c=sc.next().charAt(0);
		switch(c)
		{
		case '+':
		{
			System.out.println(n1+n2);
			break;
		}
		case '-':
		{
			System.out.println(n1-n2);
			break;
		}
		case '*':
		{
			System.out.println(n1*n2);
			break;
		}
		case '/':
		{
			System.out.println(n1/n2);
			break;
		}
		}
		System.out.println("do u want to repeat");
		option=sc.next().charAt(0);

	}while(option=='y');
		}

}
