package Serialization;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class WriteObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			FileOutputStream fos=new FileOutputStream("abc.txt");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			Employee e1=Employee.getValues();
			oos.writeObject(e1);
			System.out.println("object is written into the file");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
