package com.java.package2;
import com.java.package1.Shape;
public class Rectangle extends Shape
{
protected int len,bre;
public Rectangle()
{
len=10;
bre=20;
System.out.println("Rectangle constructer");
}
public void area()
{
System.out.println("Area"+(len*bre));
}
}
