package action;

import java.util.ArrayList;

import dao.CustomerSearchDBAccess;
import jakarta.servlet.http.HttpServletRequest;
import model.Customer;
import model.OrderControlUtility;

public class CustomerSearchAction {
	public String execute(HttpServletRequest request, HttpServleReponse response) throws Exception{
		String tel = request.getParameter("tel");
		String kana = request.getParameter("kana");
		
		if(tel == null && kana == null) {
			return "CustomerSearch.jsp";
		}
		
		if (tel == null) tel = "";
		tel = tel.trim();
		
		if(kana == null) kana = "";
		kana = kana.trim();
		
		ArrayList<Customer> list = null;
		CustomerSearchDBAccess dao = new CustomerSearchDBAccess();
		OrderControlUtility util = new OrderControlUtility();
		
		try {
			if (!"".equals(tel) && !"".equals(kana)) {
				list = dao.searchCustomer(tel, kana);
			} else if (!"".equals(tel) && "".equals(kana)) {
				list = dao .searchCustomerByTel(tel);
			} else if ("".equals(tel) && !"".equals(kana)) {
				list = dao.searchCustomerByKana(kana);
			} else {
				list = new ArrayList<Customer>();
			}
			
			String[][] customerData = util.customerToArray(list);
			request.setAttribute("customerList", customerData);
			
		} catch (Exception e) {
			System.err.println("アクションクラスの処理中にエラーが発生しました。");
			e.printStackTrace();
			throw e;
		}
		
		return "CustomerSearch.jsp";
				
	}

}
