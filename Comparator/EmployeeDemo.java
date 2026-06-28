package Comparator;
import java.util.*;

public class EmployeeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> al=new ArrayList();
		al.add(new Employee(123,"Yeshu"));
		al.add(new Employee(124,"nani"));
		al.add(new Employee(125,"sunny"));
		al.add(new Employee(126,"kushal"));
		al.add(new Employee(127,"shashank"));
		System.out.println(al);
		Comparator<Employee> c=(e1,e2)->(e1.empid<e2.empid)?-1:(e1.empid>e2.empid)?1:0;
		Collections.sort(al,c);
		System.out.println(al);
		

	}

}
