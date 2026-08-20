package model;

import java.util.ArrayList;
import java.util.Calendar;

public class OrderControlUtility {

	public static String[][] customerToArray(ArrayList<Customer> list) {
		if (list == null || list.isEmpty()) {
			return new String[0][5];
		}
		
		String[][] tableData = new String[list.size()][5];
		
		for (int i = 0; i < list.size(); i++) {
			Customer customer = list.get(i);
			
			tableData[i][0] = String.valueOf(customer.getCustId());
			tableData[i][1] = customer.getCustName();
			tableData[i][2] = customer.getKana();
			tableData[i][3] = customer.getTel();
			tableData[i][4] = customer.getAddress();
		}
		
		return tableData;
	}
	
	public static String[][] itemToArray(ArrayList<Object> list) {
		return new String[0][0];
	}
	
	public static String[][] orderToArray(ArrayList<Object> list) {
		return new String[0][0];
	}
	
	public static String getDate() {
		Calendar cal = Calendar.getInstance();
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH);
		int day = cal.get(Calendar.DATE);
		
		return year + "-" + month + "-" + day;
	}
}
