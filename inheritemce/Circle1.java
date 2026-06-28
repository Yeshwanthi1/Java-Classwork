package inheritemce;

public class Circle1 extends Shape1{
	int r;
	Circle1(int r)
	{
		super(10,20);
		this.r=r;
		System.out.println("circle constructer");
	}
	void display2()
	{
		System.out.println("radius "+r);
		System.out.println("circle Area= "+(3.14*r*r));
		System.out.println("from circle method");
	}

	

}
