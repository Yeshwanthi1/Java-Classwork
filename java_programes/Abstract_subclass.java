package java_programes;

public class Abstract_subclass extends Abstractdemo {
	Abstract_subclass()
	{
		System.out.println("this is sub class constructer");
	}

	@Override
	void addition() {
		// TODO Auto-generated method stub
		int res=num1+num2;
		System.out.println(res);
	}
	void show()
	{
		System.out.println("show method from subclass");
	}
	public static void main(String args[])
	{
		Abstract_subclass a=new Abstract_subclass();
		a.display();
		a.addition();
		Abstractdemo ab1;//we can create refernce to abstract class
		//Abstractdemo ab2=new Abstarctdemo();//we cannot create object to abstract class
		
		//but u can assigm sublclass object to abstract class refernce like below
		
		Abstractdemo ab2=new Abstract_subclass();
		ab2.addition();
		ab2.display();
		//ab2.show(); we cant do it because ab2 is the super class refernce and it dont have show method
		a.show();//but we can do it because a belongs to subclass
	}
	

}
