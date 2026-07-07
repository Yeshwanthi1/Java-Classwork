package Serialization;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ReadObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		FileInputStream fis=new FileInputStream("abc.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Object o1=ois.readObject();
		
		Employee e1=(Employee)o1;
		System.out.println(e1);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
