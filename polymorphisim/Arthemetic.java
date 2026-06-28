package polymorphisim;

public class Arthemetic {
	int n1,n2;
	Arthemetic(int n1,int n2)
	{ 
		this.n1=n1;
	    this.n2=n2;
		
	}
	void add()
	{
		System.out.println(n1+" "+n2+"="+(n1+n2));
	}
	void add(int n1,int n2)
	{
		System.out.println(n1+"+"+n2+"="+(n1+n2));
	}
	void add(float n1,int n2)
	{
		System.out.println(n1+"+"+n2+"="+(n1+n2));
	}
	void add(int n1,int n2,int n3)
	{
		System.out.println(n1+"+"+n2+"+"+n3+"="+(n1+n2+n3));
	}
	void add(int n1,float n2)
	{
		
		System.out.println(n1+"+"+n2+"="+(n1+n2));
		
	}
	

}
