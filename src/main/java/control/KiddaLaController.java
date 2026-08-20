package control;

import java.io.IOException;

import action.CustomerSearchAction;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * URLマッピング
 */
@WebServlet("/KiddaLaController")
public class KiddaLaController  extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	                  throws ServletException, IOException {
		this.doPost(request, response);
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	                  throws ServletException, IOException{
		
		// 文字コード統一
		request.setCharacterEncoding("UTF-8");
		
		String command = request.getParameter("command");
		String forwardURL = "MainMenu.jsp";
		
		try {
			if (command == null || command.equals("")) {
				forwardURL = "MainMenu.jsp";
			} else if (command.equals("CustomerSearch")) {
				CustomerSearchAction action = new CustomerSearchAction();
				forwardURL = action.execute(request, response);
			}
		} catch (Exception e) {
			System.err.println("コントローラー処理中にエラーが発生しました！");
			e.printStackTrace();
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(forwardURL);
		dispatcher.forward(request, response);
	}

}
