package polymorphisim;

public class Arthemetic_main {
	public static void main(String args[])
	{
		Arthemetic a=new Arthemetic(10,20);
		a.add();
		a.add(10,20);
		a.add(10.2f,11);
		a.add(10,20,30);
		a.add(20,22.2f);	
	}

}
