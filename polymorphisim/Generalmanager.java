package polymorphisim;

public class Generalmanager extends Employee {
	private int perks;
	Generalmanager()
	{
		perks=1000;
	}
	void calculateSalary()
	{
		super.calculateSalary();
		System.out.println(perks+basicsalary);
	}

}
