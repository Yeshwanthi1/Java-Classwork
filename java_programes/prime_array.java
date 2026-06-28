package java_programes;


public class prime_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		for(int n:a)
		{
			int c=0;
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
				{
					c++;
				}
				
			}
			if(c==2)
			{
				System.out.print(n+" ");
			}
		}

	}

}
