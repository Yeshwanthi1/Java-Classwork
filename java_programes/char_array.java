package java_programes;
import java.util.*;


public class char_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		char []a=s.toCharArray();
		
		String rev="";
		for(int i=a.length-1;i>=0;i--)
		{
			rev=rev+a[i];	
		}
		if(s.equals(rev))
		{
		System.out.println("palindrom");
		// TODO Auto-generated method stub

	    }
		else
		{
			System.out.println("NOT PALINDROME");
		}

}}
