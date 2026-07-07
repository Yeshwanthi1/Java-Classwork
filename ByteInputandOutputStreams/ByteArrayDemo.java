package ByteInputandOutputStreams;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

public class ByteArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte[] b1= {65,66,67,68,69};
		ByteArrayInputStream bis=new ByteArrayInputStream(b1);
		ByteArrayOutputStream bos=new ByteArrayOutputStream();
		int n;
		while((n=bis.read())!=-1)
		{
			bos.write(n);
		}
		System.out.println(bos);
		byte []b2=bos.toByteArray();
		for(byte b3:b2)
		{
			System.out.println(b3);
		}

	}

}
