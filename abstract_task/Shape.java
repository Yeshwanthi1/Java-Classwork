package abstract_task;

public abstract class Shape {
	protected int len;
	protected int bre;
	Shape()
	{
		len=100;
		bre=200;
	}
	public abstract void area();
	public abstract void perimeter();
	

}
