package java_programes;

public class Employeedemo {
	private int empId;
	private String empName;
	private static String empDept;
	static
	{
		System.out.println("this is a static block");
	}
	Employeedemo()
	{ empId=1001;
	  empName="Rahul";
	  System.out.println("Statements from constructer");
	}
	Employeedemo(int id,String name)
	{
		empId=id;
		empName=name;
		System.out.println("Statements from parameterized constructer");
	}
	void display()
	{
		System.out.println("the emp id is "+empId);
		System.out.println("the emp name is "+empName);
		System.out.println("the emp dept is "+empDept);
		
	}
	static void result()
	{
		//System.out.println("the emp id is "+empId);
		//System.out.println("the emp name is "+empName);
		System.out.println("the emp dept is "+empDept);
		
		System.out.println("this is static method");
		empDept="Hr";
	}

}
