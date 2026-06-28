package Interface_task;

public class FatherMother implements Father,Mother{
	public void displayF()
	{
		System.out.println("father name is "+fname);
		System.out.println("Father age is "+fage);
	}
	public void displayM()
	{
		System.out.println("Mother name is "+mname);
		System.out.println("Mothet age is "+mage);	
	}

}
