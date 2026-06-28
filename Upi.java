interface Payment
{
	public abstract void pay();
}
class Credictcard implements Payment{
	public void pay()
	{
		System.out.println("payment done by credit card");
	}
	
}
public class Upi implements Payment {
	public void pay()
	{
		System.out.println("payment done by upi");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment c;
		c=new Credictcard();
		c.pay();
		c=new Upi();
		c.pay();
	}

}
