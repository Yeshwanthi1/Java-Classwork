package java_programes;
import java.util.Scanner;

public class variables {
    
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter int_type");
		int i=sc.nextInt();
		sc.nextLine();
		System.out.println(" enter float_type");
		float f=sc.nextFloat();
		sc.nextLine();
		System.out.println(" enter double_type");
		double d=sc.nextDouble();
		sc.nextLine();
		System.out.println(" enter string_type");
		String s1=sc.next();
		sc.nextLine();
		System.out.println(" enter string_type");
		String s2=sc.nextLine();
		sc.nextLine();
		System.out.println(" enter char_type");
		char c=sc.next().chatAt(0);
		sc.nextLine();
		System.out.println(" enter boolean_type");
		boolean b=sc.nextBoolean();
		sc.nextLine();
		
		System.out.println(i);
		System.out.println(f);
		System.out.println(d);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(c);
		System.out.println(b);
		
		
		

	}

}
