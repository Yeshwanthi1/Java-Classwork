package Interfaces;

public class Shape_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shape s=new shape();
		s.displayR();
		s.displayS();
		s.areaS();
		s.areaR();
		Rectangle r=new shape();
		s.displayR();
		s.areaR();
		//not allowed s.displayS();
		//not allowed s.areaS();
		Square q=new shape();
		q.displayS();
		q.areaS();
		//q.displayR();not allowed
		//q.areaR(); not allowed
		//but after connect square(sub) and rectangle (super)so methods in rectangle came to square
		q.displayR();
		q.areaR();
		}
	/*
	 * Rectangle.disp();
	 * Rectangle k=new shape();
	 * k.area();	 */

}
