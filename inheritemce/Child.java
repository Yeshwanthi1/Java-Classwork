package inheritemce;

public class Child extends Parent{
	int e,f;
	Child()
	{
		e=1000;
		f=2000;
		System.out.println("child constructer");
	}
	void display2()
	{
		System.out.println("e is "+e+" f is "+f);
	}
	void sum()
	{
		System.out.println("sum is"+(a+b+c+d+e+f));
	}
	
	

}
