
public class MyRunnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stubart
		Runnable r=()->{
			for(int i=0;i<=10;i++)
			{
				System.out.println("Seeta thread");
			}
		};
		Thread t=new Thread(r);
		t.start();

	}

}
