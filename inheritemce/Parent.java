package inheritemce;

public class Parent extends Grandparent{
	int c,d;
	Parent()
	{
		c=100;
		d=200;
		System.out.println("parent constructer");
	}
	void display1()
	{
		System.out.println("c is "+c+" d is "+d);
	}
	

}
