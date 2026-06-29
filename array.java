
import java.util.*;

public class array {
	public static void updateElement(int arr[],int size,int position,int value)
	{
		if(position>0 && position<arr.length)
		{
		arr[position-1]=value;
		}
		else
		{
			System.out.println("not posible");
		}
		
		
	}
	public static void DeleteElement(int arr[],int size,int position)
	{
		int arr2[]=new int[size-1];
		for(int i=0;i<arr2.length;i++)
		{
			if(i<position)
			{
				arr2[i]=arr[i];
			}	
			else
			{
				arr2[i]=arr[i+1];
			}	
		}
		System.out.println(Arrays.toString(arr2));
		
		
	}
	public static void MoveZeros(int arr[],int size)
	{
		int arr3[]=new int[size];
		int j=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr3[j]=arr[i];
				j++;
			}
		}
		System.out.println(Arrays.toString(arr3));
	}
	public static void majorityElement(int arr[],int size)
	{
		for(int i=0;i<arr.length;i++)
		{
			int c=0;
			for(int j=0;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					c++;
				}
			}
			if(c>=arr.length/2)
			{
				System.out.println(arr[i]);
				break;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]= {1,2,3,3,3,4,4,3,4};
		//ArrayList<Integer> a1[]=new ArrayList<Integer>();
		//int a1[]=new int[a.length+1];
		//array.updateElement(a, a.length, 3, 100);
		//array.DeleteElement(a,a.length,2);
		//array.MoveZeros(a,a.length);
		array.majorityElement(a,a.length);
		
		//System.out.println(Arrays.toString(a));
		
		/*for(int i=0;i<a1.length;i++)
		{
			//inserting  old array value before position
			if(i<position)
			{
				a1[i]=a[i];
			}
			//inserting new value at specific position
			else if(i==position)
			{
				a1[i]=value;
			}
			//inserting remaining value of old array  after position
			else
			{
				a1[i]=a[i-1];
			}	
		}
		for(int i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]+" ");
		}
		//System.out.println(Arrays.toString(a1));*/
	}
}
