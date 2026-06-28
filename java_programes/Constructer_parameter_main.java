package java_programes;

public class Constructer_parameter_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructer_parameter cd=new Constructer_parameter(21,20);

		Constructer_parameter sys=new Constructer_parameter(cd);
		System.out.println(sys.num1);
		System.out.println(cd.num1);
		
		
		//cd.Constructer_parameter(11,20,30);
		
	}

}
