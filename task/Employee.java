package task;

public class Employee {
	private int empid;
	private String empname;
	private double empsalary;
	public Employee(int empid,String empname,double empsalary )
	{
		this.empid=empid;
		this.empname=empname;
		this.empsalary=empsalary;
	}
	public int getEmpid()
	{
		return empid;
	}
	public String getEmpname()
	{
		return empname;
	}
	public double getEmpsalary()
	{
		return empsalary;
	}
	public void displayemployeedetails()
	{
		System.out.println("id= "+empid);
		System.out.println("name= "+empname);
		System.out.println("salary= "+empsalary);
	}
	
	

}
