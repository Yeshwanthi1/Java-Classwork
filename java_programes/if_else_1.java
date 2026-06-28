package java_programes;
import java.util.*;

public class if_else_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int  amount=sc.nextInt();
		int total=5000;
		if(amount<=total)
		{
			System.out.println("withdraw succesfull");
			System.out.println("remaing balance= "+(total-amount));
		}
		else
		{
			System.out.println("insufficient balance");
		}
		

	}

}
