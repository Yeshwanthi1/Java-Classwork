package java_programes;
import java.util.*;


public class login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String user=sc.next();
		String pwd=sc.next();
		while (!user.equals("Yeshu") || !pwd.equals("123"))
		{
			System.out.println("Invalid details");
			user=sc.next();
			pwd=sc.next();	
		}
		if(user=="Yeshu" && pwd=="123")
		{
			System.out.println("Login sucessfull");
		}
		
		
		

	}

}
