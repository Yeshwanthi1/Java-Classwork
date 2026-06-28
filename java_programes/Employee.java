package java_programes;

public class Employee {
	int empid;
	String empname;
	String empadd;
	int empsal;
	public Employee(int empid,String empname,String empadd,int empsal)
	{
		this.empid=empid;
		this.empname=empname;
		this.empadd=empadd;
		this.empsal=empsal;
	}
	
	public String toString()
	{
		return ("Employee [empid="+empid+", empname="+empname+", empadd="+empadd+" ,empsal="+empsal+"]");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee(1,"yeshu","narpal",900000);
		Employee emp2=new Employee(2,"nani","obulapuram",600000);
		Employee emp3=new Employee(3,"sunny","narpal",800000);
		Employee emp4=new Employee(4,"kushal","kuder",700000);
		Employee emp5=new Employee(5,"shashi","guntakal",500000);
		Employee employees[]={emp1,emp2,emp3,emp4,emp5};
		for(int i=0;i<employees.length;i++)
		{
			System.out.println(employees[i]);
		}
		
		

	}

}
