import java.util.*;
public class sec_max_min {
	public static void sec_max(int a[])
	{
		int max=Integer.MIN_VALUE;
		int sec_max=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				sec_max=max;
				max=a[i];
			}
			else if(a[i]>sec_max && a[i]!=sec_max)
			{
				sec_max=a[i];
			}
		}
		System.out.println(sec_max);
	}
	public static void sec_min(int a[])
	{
		int min=Integer.MAX_VALUE;
		int sec_min=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				sec_min=min;
				min=a[i];
			}
			else if(a[i]<sec_min && a[i]!=sec_min)
			{
				sec_min=a[i];
			}
		}
		System.out.println(sec_min);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		sec_max(a);
		sec_min(a);

	}

}
