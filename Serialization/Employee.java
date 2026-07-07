
package Serialization;
import java.io.Serializable;
import java.util.*;

public class Employee implements Serializable{
	private int empId;
	private String empName;
	transient private String empDept;
	public Employee()
	{
		
	}
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empDept=" + empDept + "]";
	}

	public Employee(int empId, String empName, String empSal) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empDept = empSal;
	}
	static Employee getValues()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter employee number");
		int eno=sc.nextInt();
		System.out.println("enter employee name");
		String ename=sc.next();
		sc.nextLine();
		System.out.println("enter employee department");
		String edept=sc.nextLine();
		Employee e1=new Employee(eno,ename,edept);
		return e1;
	}

}
