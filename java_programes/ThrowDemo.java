package java_programes;

public class ThrowDemo {
	public static void displayException()
	{
		try
		{
			throw new NullPointerException("Operartion perform with variable having null");
			
		}
		catch(Exception e)
		{
			try {
			System.out.println(e);
			throw e;}
			catch(Exception e1)
			{
				System.out.println(e1);
				throw e1;
			}
		}
	}
	public static void main(String args[])
	{
		//ThrowDemo t=new ThrowDemo();
		
		try {
		ThrowDemo.displayException();
		}
		catch(Exception e2)
		{
			System.out.println(e2);
		}
	}

}
