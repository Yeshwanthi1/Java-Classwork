package inheritemce;

public class Rectangle extends Shape{
	Rectangle()
	{
		super(10,20);
		len=10;
		bre=20;
		System.out.println("Statement from sub class constructer");
		
	}
	void printValues()
	{
		System.out.println(this.hashCode());
		System.out.println(super.hashCode());
		System.out.println(this.getClass());
		System.out.println(super.getClass());
	}
	void area()
	{
		int res=len*bre;
		System.out.println("the result"+res);
	}

}
