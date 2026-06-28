package java_programes;

public class Constructer_parameter {
	int num1;
	private int num2;
	private int num3;
	Constructer_parameter(int a,int b)
	{
		num1=a;
	    num2=b;
		System.out.println("Statement from non paramitersized consructer");
	}
	Constructer_parameter(int num1,int num2,int num3)
	{
		this.num1=num1;
		this.num2=num2;
		this.num3=num3;
		this.displayValues();
		System.out.println("Statement from non paramitersized consructer");
	}
	 private void displayValues()
	{
		System.out.println("the value of num1 is "+num1);
		System.out.println("the value of num2 is "+num2);
		System.out.println("the value of num3 is "+num3);
		
	}
	 Constructer_parameter(Constructer_parameter c1)
	 {
		 num1=c1.num1;
		 num2=c1.num2;
		 System.out.println(num1+" "+num2);
		 
	 }
	

}
