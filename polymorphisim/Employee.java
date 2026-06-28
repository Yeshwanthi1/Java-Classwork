package polymorphisim;

public class Employee {
	protected int empno;
	protected float basicsalary;
	Employee()
	{
		empno=123;
		basicsalary=1234.56f;
		System.out.println("Statement from constructer");
	}
	void calculateSalary()
	{
		System.out.println("the salary is "+basicsalary);
	}

}
