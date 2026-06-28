package Exception_Task;
import java.util.*;

public class LoginPage  {
	Scanner sc=new Scanner(System.in);
	LoginPage()
	{
		System.out.println("from loginpage constructer");
	}
	public void checkLogin()
	{
		String pwd=sc.nextLine();
		if(pwd!="Yeshu")
		{
			try
			{
			throw new InvalidPasswordException("enterd wrong password");
			}
			catch(InvalidPasswordException e)
			{
				System.out.println(e);
			}
		}
		
	}
	public static void main(String args[])
	{
		LoginPage l=new LoginPage();
		l.checkLogin();
	}

}
