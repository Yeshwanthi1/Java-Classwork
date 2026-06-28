package java_programes;

import java.util.Arrays;
import java.util.List;

class PaymentUtil
{
	static double calculateEmi(double amount)
	{
		return amount*0.67;
	}
	public void show(String msg)
	{
		System.out.println(msg);
	}
}

public class MethodsRefDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers=Arrays.asList(10,-10,20,-30,40);
		numbers.stream().map(Math::abs).forEach(System.out::println);
		List<Double> amount=Arrays.asList(1200.78,488.83);
		amount.stream().map(PaymentUtil::calculateEmi).forEach(System.out::println);
		PaymentUtil pt=new PaymentUtil();
		List<String> message=Arrays.asList("hello","welcom","to","sleeping","world");
		message.forEach(pt::show);
		
		

	}

}
