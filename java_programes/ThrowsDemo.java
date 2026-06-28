package java_programes;

public class ThrowsDemo {
	public static void displayException() throws NullPointerException
	{
		throw new NullPointerException("null pointer exception");
		
	}
	public static void main(String args[])
	{
		ThrowsDemo d=new ThrowsDemo();
		ThrowsDemo.displayException();
	}
	

}
