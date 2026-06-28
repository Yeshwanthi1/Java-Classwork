package Interfaces;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLInput;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;

public class shape implements Rectangle, Square{
	@Override
	public void displayS() {
		
		
		System.out.println("the value of side"+side);// TODO Auto-generated method stub

	}

	@Override
	public void areaS() {
		
		System.out.println("the area of square "+side*side);
		// TODO Auto-generated method stub

	}

	@Override
	public void displayR() {
		//TODO Auto-generated method stub
		System.out.println("the value of len is "+len);
		System.out.println("the value of bre is "+bre);
	}

	@Override
	public void areaR() {
		// TODO Auto-generated method stub
		System.out.println("area of rectangle is "+(len*bre));

	}

}
