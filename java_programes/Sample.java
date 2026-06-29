package com.java.basics.userdefined;
public class Sample
{
protected int a,b;
public Sample()
{
a=100;
b=200;
System.out.println("This is a sample class construter from user defined package");
}
public void display()
{
System.out.println("the value of a is "+a);
System.out.println("the value of b is "+b);
}
}