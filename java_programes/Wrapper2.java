package java_programes;

public class Wrapper2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer i1=100;
		Integer i2=200;
		String str=i1.toString();
		Integer k=10;
		System.out.println(k.toString());
		Integer i3=Integer.getInteger(str);//system property of integer format
		double i4=Double.parseDouble(str);
		String i5=Integer.toBinaryString(10);
		String i6=Integer.toOctalString(10);
		String i7=Integer.toHexString(10);
		System.out.println(i1+" "+i2+" "+str+" "+i3+" "+i4+" "+i5+" "+i6+" "+i7);

	}

}
