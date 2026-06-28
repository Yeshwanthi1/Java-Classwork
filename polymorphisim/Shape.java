package polymorphisim;

public class Shape{
	private int len,bre;
	Shape()
	{
		len=10;
		bre=20;
		System.out.println("from shape constructer");
	}
	void display()
	{
		System.out.println("the value of len "+len);
		System.out.println("the value of bre "+bre);
	}
	void area()
	{
		int res=len*bre;
		System.out.println("rectangel area"+res);
		
	}
	int area(int side)
	{
		int res=side*side;
		return res;
		
	}
	void area(float f1)
	{
		float res=3.14f*f1*f1;
		System.out.println("circle area"+res);
		
	}
	float area(int h,float base )
	{
		float res=0.5f*base*h;
		return res;
		
	}

}
