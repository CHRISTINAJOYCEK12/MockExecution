package com.crm.VtigerMock.WebDriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int generateRandomNumber( ) {
		Random ranDom = new Random();
	int randomNum	=ranDom.nextInt(5000);
	return randomNum;
	}
	
	
	/*to capture current date*/
	public String getSystemStartDateYYYYMMDD() {
		Date dateObj  = new Date();
		SimpleDateFormat sdf =  new SimpleDateFormat("yyyy-MM-dd");
		String date =sdf.format(dateObj);
		
		return date;
		}
	
	/*to capture Required endDate  date*/
	public String getRequiredEndDateYYYYDDMM( int days ) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal1 =Calendar.getInstance() ;
		cal1.add(Calendar.DAY_OF_MONTH, days);
	String actualenddate=sdf.format(cal1.getTime());
	return actualenddate;
	
		
	}
	
}
