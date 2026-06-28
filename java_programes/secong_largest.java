package java_programes;
import java.util.*;


public class secong_largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int []a=new int[10];
		int temp;
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++)
		{
			for(int j=i;j<a.length;j++)
			{
				if (a[i]>a[j])
						{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
						}
			}
		}
		System.out.println(a[a.length-2]);
	}

}
