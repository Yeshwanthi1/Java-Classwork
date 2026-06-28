package java_programes;
class SuperDemo
{
	int salary=60000;
	public void getSalary(int salary)
	{
		salary=50000;
		System.out.println("my parent salary is:"+salary);
	}
}

public class ThisDemo extends SuperDemo{

	
		// TODO Auto-generated method stub
		int salary=30000;
		public void getSalary(int salary)
		{
			salary=2000;
			System.out.println("my salary is:"+salary);
			System.out.println("my global salary is:"+this.salary);
			super.getSalary(40000);
			System.out.println("my parent global salary is:"+super.salary);
		}
		public static void main(String args[])
		{
			ThisDemo td=new ThisDemo();
			td.getSalary(10000);
		}

	}


