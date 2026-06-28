package polymorphisim;

public class Constructer_overloading {
	private int a,b;
	private float c;
	public Constructer_overloading() {
		System.out.println("default constructer");
	}

	public Constructer_overloading(int a) {
		this.a = a;
		System.out.println(a);
		
	}

	public Constructer_overloading(int a, int b) {
		this.a = a;
		this.b = b;
		System.out.println(a+b);
	}
	public Constructer_overloading(float a, int b) {
		this.c = a;
		this.b = b;
		System.out.println(a+b);
	}
	public static void main(String args[])
	{
		Constructer_overloading c=new Constructer_overloading();
		Constructer_overloading c1=new Constructer_overloading(10);
		Constructer_overloading c2=new Constructer_overloading(11,20);
		Constructer_overloading c3=new Constructer_overloading(11.5f,20);
	}

}
