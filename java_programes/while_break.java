package java_programes;
import java.util.*;

public class while_break {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		
		while(n1<=n2)
		{
			
			if(n1%2!=0)
			{n1++;
				continue;
			}
			System.out.println(n1);
			n1++;
		}

	}

}
