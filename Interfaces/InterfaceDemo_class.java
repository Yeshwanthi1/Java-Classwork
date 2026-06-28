package Interfaces;

public class InterfaceDemo_class implements InterfaceDemo{
	InterfaceDemo_class()
	{
		System.out.println("from interfaceDemo_class constructer");
	}
	public void display()
	{
		System.out.println("the value of a is "+a);
		System.out.println("The value of b is "+b);
	}
	public void addition()
	{
		System.out.println("the result is "+(a+b));
		
	}

}
