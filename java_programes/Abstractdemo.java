package java_programes;

public abstract class Abstractdemo {
	protected int num1;
	protected int num2;
	Abstractdemo()
	{
		num1=100;
		num2=200;
		System.out.println("from abstract constructer");
	}
	void display()
	{
		System.out.println(num1+" "+num2);
	}
	abstract void addition();

}
