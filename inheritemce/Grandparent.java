package inheritemce;

public class Grandparent {
	int a,b;
	Grandparent()
	{
		a=10;
		b=20;
		System.out.println("from grand parent constructer");
	}
	void showValues()
	{
		System.out.println("a is "+a+" b is "+b);
	}

}
