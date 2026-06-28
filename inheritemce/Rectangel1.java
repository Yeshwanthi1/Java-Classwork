package inheritemce;

public class Rectangel1 extends Shape1 {
	int len,bre;
	Rectangel1(int len,int bre)
	{
		super(10,20);
		this.len=len;
		this.bre=bre;
		System.out.println("rectangle constructer");
	}
	void display2()
	{
		System.out.println("length= "+len+"  bredth= "+bre);
		System.out.println("rectangle Area= "+(len*bre));
		System.out.println("from rectangle method");
	}

}
