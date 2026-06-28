package inheritemce;

public class Shape1 
{int a,b;
	Shape1(int a,int b)
	{
		this.a=a;
		this.b=b;
		
		System.out.println("from shape constructer");
	}
	void display1()
	
	{
		System.out.println(a+" "+b);
		System.out.println("shape class method");
	}
	

}
