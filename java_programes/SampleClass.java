package java_programes;

import java.util.Objects;

public class SampleClass {
	private int num1;
	private int num2;
	SampleClass()
	{
		num1=100;
		num2=200;
	}
	void display()
	{
		System.out.println(num1+" "+num2);
	}
	/*@Override
	public String toString() {
		return "SampleClass [num1=" + num1 + ", num2=" + num2 + "]";
	}*/
	@Override
	public int hashCode() {
		return Objects.hash(num1, num2);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SampleClass other = (SampleClass) obj;
		return num1 == other.num1 && num2 == other.num2;
	}
	

	

}
