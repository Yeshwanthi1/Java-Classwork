package inheritemce;

public class Department extends Employee{
	Department()
	{   super(10,40000);
		System.out.println("department constructer");
	}
	public void salary()
	{
		if(empsal>50000)
		{
			System.out.println("manager");
		}
		else if(empsal<50000 && empsal>30000)
		{
			System.out.println(" assistent manager");	
		}
		else
		{
			System.out.println("employee");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Department d=new Department();
		
		d.salary();
		
		

	}

}
