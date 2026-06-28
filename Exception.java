
public class Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			int arr[]=new int[5];
			arr[5]=20/0;
			String s=null;
			int x=Integer.parseInt(s);
			System.out.println("no error"+s+" "+x);
		}
		catch(ArithmeticException e)
		{
			System.out.println("dont give denominator as zero");
			System.out.println(e.getMessage());
			System.out.println();
			
		}
		catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("array out of index");
			System.out.println(a.getMessage());
		}
		catch(NullPointerException n)
		{
			System.out.println("numm dont have length");
		}
		catch(NumberFormatException n)
		{
			System.out.println("cant convert string chars intto number");
			System.out.println(n.getMessage());
		}
		finally
		{
			System.out.println("alwats executed");
		}
		System.out.println("remaing");

	}

}
