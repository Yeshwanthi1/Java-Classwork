package java_programes;

public class UserDefinedException {
	UserDefinedException()
	{
		System.out.println("Statement form user defined exception");
	}
	public void CheckStatus()
	{
		int deposit=10000;
		int withdraw=20000;
		if(deposit>withdraw)
		{
			int balance=deposit-withdraw;
			
		}
		else
		{
			//try
			//{
			throw new InSufficientFundsException("funds are not available");
			//}
			//catch(Exception e)
			//{
				//System.out.println(e);
			//}
		}
	}
	public static void main(String args[]) throws InSufficientFundsException
	{
		UserDefinedException u=new UserDefinedException();
		u.CheckStatus();
		
	}

}
