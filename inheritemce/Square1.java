package inheritemce;

public class Square1 extends Shape1{
	int s;
	Square1(int s)
	
	{
		super(10,20);
		this.s=s;
		System.out.println("square constructer");
	}
	void display2()
	{
		System.out.println("side = "+s);
		System.out.println("square Area= "+(s*s));
		System.out.println("from square method");
	}

}
