package java_programes;
import java.util.*;

public class pattern_alphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		int n=sc.nextInt();
		for(int i=0;i<=n;i++)
		{
			for(int j=0;j<=(n-i);j++)
			{
				System.out.print(s.charAt(j));
			}
			System.out.println();
		}

	}

}
