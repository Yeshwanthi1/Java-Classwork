import java.util.Scanner;
class Ifelseexample
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int salary=sc.nextInt();
int empnum=sc.nextInt();
if (salary>50000)
{
double ta=salary*0.2;
double da=salary*0.15;
double pf=salary*0.10;
double net=salary+(ta+da-pf);
System.out.println(ta);
System.out.println(da);
System.out.println(pf);
System.out.println(net);
}
else if(salary<50000 && salary>20000)
{
double ta=salary*0.15;
double da=salary*0.1;
double pf=salary*0.05;
double net=salary+(ta+da-pf);
System.out.println(ta);
System.out.println(da);
System.out.println(pf);
System.out.println(net);
}
else if(salary<20000 && salary>10000)
{
double ta=salary*0.10;
double da=salary*0.05;
double pf=salary*0.025;
double net=salary+(ta+da-pf);
System.out.println(ta);
System.out.println(da);
System.out.println(pf);
System.out.println(net);
}
else if(salary<10000)
{
double ta=salary*0.05;
double da=salary*0.025;
double pf=salary*0.025;
double net=salary+(ta+da-pf);
System.out.println(ta);
System.out.println(da);
System.out.println(pf);
System.out.println(net);

}

}}

