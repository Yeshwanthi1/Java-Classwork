package polymorphisim;

public class Shape_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s=new Shape();
		s.area();
		System.out.println("square area "+s.area(100));
		s.area(12.90f);
		System.out.println("traingle area "+s.area(12,12.34f));
		
		

	}

}
