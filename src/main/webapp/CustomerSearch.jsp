<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>顧客情報検索</title>
</head>
<body>
                   <h1>顧客情報検索</h1>
                   <hr>
                   <form action="/KiddaLa/KiddaLaController" method="post">
                   <input type="hidden" name= "command" value="CustomerSearch">
                   
                   <table border="1">
                      <tr>
                           <td>電話番号</td>
                           <td><input type="text" name="tel"></td>
                      </tr>
                      <tr>
                           <td>フリガナ</td>
                           <td><input type="text" name="kana"></td>
                      </tr>
                   </table>
                   <br>
                   <input type="submit" value="検索開始">
                   </form>
                   <br>
                   <a href="KiddaLaController">メインメニューに戻る</a>
                   
<%
String[][] customerList = (String[][]) request.getAttribute("customerList");
if (customerList != null) {
	out.println("<br><br><h2>検索結果</h2>");
	out.println("<table border='1'>");
	out.println("<tr bgcolor='CCCCCC'><th>顧客ID</th><th>フリガナ</th><th>電話番号</th><th>住所</th></tr>");
	
	if (customerList.length > 0) {
		for (int i = 0; i < customerList.length; i++) {
			out.println("<tr>")
			out.println("<td>" + customerList[i][0] + "</td>");
			out.println("<td>" + customerList[i][1] + "</td>");
			out.println("<td>" + customerList[i][2] + "</td>");
			out.println("<td>" + customerList[i][3] + "</td>");
			out.println("<td>" + customerList[i][4] + "</td>");
			out.println("</tr>");
		}
	} else {
		out.println("<tr><td colspan='5' style='color: red; text-align: center;'>該当する顧客情報が見つかりませんでした。</td></tr>");
	}
	
	out.println("</table>");
}
%>

</body>
</html>