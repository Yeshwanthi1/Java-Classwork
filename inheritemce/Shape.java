package inheritemce;

public class Shape {
	protected int len,bre;
	Shape()
	{
		len=100;
		bre=200;
		System.out.println("from constructer");
	}
	Shape(int a,int b)
	{
		len=a;
		bre=b;
		System.out.println("from constructer");
	}
	public void display()
	{
		System.out.println("the value of len is"+len);
		System.out.println("the value of bre is"+bre);
		
	}
}
