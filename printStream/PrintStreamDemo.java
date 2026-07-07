package printStream;
import java.io.PrintWriter;

public class PrintStreamDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrintWriter ps=new PrintWriter(System.out,true);//true flesh the previous data and new data written into console
		ps.println("yeshwanthi");
		ps.println(46);
		ps.println(46.64f);
		String str="codegane";
		ps.printf("%s", str);

	}

}
