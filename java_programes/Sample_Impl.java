import com.java.basics.userdefined.Sample;
class Sample_sub extends Sample
{
public Sample_sub()
{
System.out.println("from sample sub constructer");
}
public void addition()
{
System.out.println("result"+(a+b));
}
}
public class Sample_Impl
{
public static void main(String args[])
{
Sample_sub s1=new Sample_sub();
s1.display();
s1.addition();
}}