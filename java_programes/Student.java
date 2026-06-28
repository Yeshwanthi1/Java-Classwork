package java_programes;

public class Student {
	private int stu_id; 
	private String stu_name;
	static String stu_dept;
	void setter(int id,String name,String dept)
	{
		stu_id=id;
		stu_name=name;
		stu_dept=dept;
	}
	void display()
	{
		System.out.println("id= "+stu_id);
		System.out.println("name= "+stu_name);
		System.out.println("dept= "+stu_dept);
	}

}
