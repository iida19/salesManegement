package testSales;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TestSales")
public class TestSales extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		// Getデータの取得
		request.setCharacterEncoding("UTF-8");
		String g1 = request.getParameter("key");
		String g2 = request.getParameter("mode");
		
		boolean delete = false;
		if (g2 != null && g2.equals("削除メニューへ")) {
			delete = true;
		}
		
		
		// csv読み込み
		String fileName = getServletContext().getRealPath("/WEB-INF/sales.csv");
		File fn = new File(fileName);
		BufferedReader br = null;
		List<String[]> salesResultList = new ArrayList<String[]>();
		List<String[]> searchResultList = new ArrayList<String[]>();
		boolean found = false;
		
		
		if (fn != null) {
			
			try {
			
				br = new BufferedReader(new FileReader(fn));
				
				String line;
				while ((line=br.readLine()) != null) {
					
					if (line.contains(",")) {
						String[] lines = line.split(",");
						salesResultList.add(lines);
						
						if (g1 != null && !g1.isBlank() && line.contains(g1)) {
							found = true;
							searchResultList.add(lines);
						}
						
					}	
					
				}
				
			} catch (IOException e) {
				e.printStackTrace();
				
			} finally {
				
				try {
					if (br != null) {
						br.close();
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
				
			}
			
		}
		
		
		// HTML生成
		response.setContentType( "text/html; charset=UTF-8" );
		PrintWriter out = response.getWriter();
						
		out.println("<!DOCTYPE html>");
		out.println("<html lang=\"ja\">");
		out.println("<head>");
		out.println("<meta charset=\"UTF-8\">");
		out.println("<title>売上管理表</title>");
		out.println("<link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\">");
		out.println("</head>");
		out.println("<body>");
		
		out.println("<div class=\"formarea\">");
		out.println("<div class=\"registerbox\">");
		out.println("<form action=\"TestSales\" method=\"post\">");
		out.println("<div class=\"registerinputs\">");
		out.println("売上金額：<input type=\"text\" name=\"salesAmount\"><br>");
		out.println("担当者　：<input type=\"text\" name=\"salesMan\"><br>");
		out.println("販売内容：<input type=\"text\" name=\"salesObject\">");
		out.println("</div>");
		out.println("<div class=\"registerbutton\">");
		out.println("<input type=\"submit\" value=\"登録\"><br>");
		out.println("</div>");
		out.println("</form>");
		out.println("</div>");
		
		out.println("<div class=\"searchbox\">");
		out.println("<form action=\"TestSales\" method=\"get\">");
		out.println("<div class=\"searchinput\">");
		out.println("キーワード：<input type=\"text\" name=\"key\"><br>");
		out.println("</div>");
		out.println("<div class=\"searchbutton\">");
		out.println("<input type=\"submit\" value=\"検索\"><br>");
		out.println("<a class=\"buttonlink\" href=\"TestSales\">一覧に戻る</a>");
		out.println("</div>");
		out.println("</form>");
		out.println("</div>");
		out.println("</div>");
		
		
		if (delete) {
			out.println("<form action=\"TestSales\" method=\"post\">");
		}
		
		if (g1 != null && !g1.isBlank() && found) {
			out.println("<table border=\"2\">");
			out.println("<div class=\"tableheader\">");
			out.println("<tr>");
			
			if (delete) {
				out.println("<th></th>");
			} else {
				out.println("<th>番号</th>");
			}
			
			out.println("<th>売上金額</th>");
			out.println("<th>担当者</th>");
			out.println("<th>販売内容</th>");
			out.println("</tr>");
			out.println("</div>");
			
			for (int i = 0; i < searchResultList.size(); i++) {
				out.println("<tr>");
				out.println("<td>");
				
				if (delete) {
					out.println("<input type=\"radio\" name=\"choice\" value=\"" + i +"\">");
				} else {
					out.println(i+1);
				}
				
				out.println("</td>");
				for (int j = 0; j < (searchResultList.get(i).length); j++) {
					out.println("<td>");
					out.println(searchResultList.get(i)[j]);
					out.println("</td>");
				}
				out.println("</tr>");
			}
			out.println("</table>");
			
		} else if (g1 != null && !g1.isBlank() && found == false) {
			out.println("検索結果はありません");
			
		} else if (g1 == null) {	
			out.println("<table border=\"1\">");
			out.println("<tr>");
			
			if (delete) {
				out.println("<th></th>");
			} else {
				out.println("<th>番号</th>");
			}
			
			out.println("<th>売上金額</th>");
			out.println("<th>担当者</th>");
			out.println("<th>販売内容</th>");
			out.println("</tr>");
			for (int i = 0; i < salesResultList.size(); i++) {
				out.println("<tr>");
				out.println("<td>");
				
				if (delete) {
					out.println("<input type=\"radio\" name=\"choice\" value=\"" + i +"\">");
				} else {
					out.println(i+1);
				}
				
				out.println("</td>");
				for (int j = 0; j < (salesResultList.get(i).length); j++) {
					out.println("<td>");
					out.println(salesResultList.get(i)[j]);
					out.println("</td>");
				}
				out.println("</tr>");
			}
			out.println("</table>");
			
		}
		
		if (delete) {
			out.println("<div class=\"deletebutton\">");
			out.println("<input type=\"submit\" value=\"削除\">");
			out.println("</div>");
			out.println("</form>");
		} else {
			out.println("<form action=\"TestSales\" method=\"get\">");
			out.println("<div class=\"deletebutton\">");
			out.println("<input type=\"submit\" name=\"mode\" value=\"削除メニューへ\">");
			out.println("</div>");
			out.println("</form>");
		}
		
		out.println("</body>");
		out.println("</html>");
		
	}	
		
		
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Postリクエスト内容を受け取る
		request.setCharacterEncoding("UTF-8");
		String[] p = new String[3];
		p[0] = request.getParameter("salesAmount");
		p[1] = request.getParameter("salesMan");
		p[2] = request.getParameter("salesObject");
		
		String dc =request.getParameter("choice");
		boolean delete = false;
		int deleteChoice = 0;
		if (dc != null) {
			deleteChoice = Integer.parseInt(dc);
			delete = true;
		}	
		
		
		
		// ファイル読み込み
		String fileName = getServletContext().getRealPath("/WEB-INF/sales.csv");
		File fn = new File(fileName);
		BufferedReader br = null;
		List<String[]> salesResultList = new ArrayList<String[]>();
		List<String> keepResultList = new ArrayList<String>();
		
		if (fn != null) {
			
			try {
			
				br = new BufferedReader(new FileReader(fn));
				
				String line;
				while ((line=br.readLine()) != null) {
					
					if (line.contains(",")) {
						keepResultList.add(line);
						String[] lines = line.split(",");
						salesResultList.add(lines);
					}	
					
				}
				
			} catch (IOException e) {
				e.printStackTrace();
				
			} finally {
				
				try {
					if (br != null) {
						br.close();
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
				
			}
			
		}
		
		if (p[0] != null && p[1] != null && p[2] != null && !p[0].isBlank() && !p[1].isBlank() && !p[2].isBlank()) {

		    salesResultList.add(p);

		    String s = p[0] + "," + p[1] + "," + p[2];
		    keepResultList.add(s);
		}
		
		
		// 削除
		if (delete) {
			salesResultList.remove(deleteChoice);
			keepResultList.remove(deleteChoice);
		}
		
		
		// ファイル書き込み
		PrintWriter pw = null;
		
		try {
			
			pw = new PrintWriter(new FileWriter(fileName));
			
			for (String st : keepResultList) {
				if (st != null) {
					pw.println(st);
				}
			}
			
		} catch (IOException e) {
			e.printStackTrace();
			
		} finally {
			pw.close();
		}
		
		
		
		// HTML表示
		
		response.setContentType( "text/html; charset=UTF-8" );
		PrintWriter out = response.getWriter();
						
		out.println("<!DOCTYPE html>");
		out.println("<html lang=\"ja\">");
		out.println("<head>");
		out.println("<meta charset=\"UTF-8\">");
		out.println("<title>売上管理表</title>");
		out.println("<link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\">");
		out.println("</head>");
		out.println("<body>");
		
		out.println("<div class=\"formarea\">");
		out.println("<div class=\"registerbox\">");
		out.println("<form action=\"TestSales\" method=\"post\">");
		out.println("<div class=\"registerinputs\">");
		out.println("売上金額：<input type=\"text\" name=\"salesAmount\"><br>");
		out.println("担当者　：<input type=\"text\" name=\"salesMan\"><br>");
		out.println("販売内容：<input type=\"text\" name=\"salesObject\">");
		out.println("</div>");
		out.println("<div class=\"registerbutton\">");
		out.println("<input type=\"submit\" value=\"登録\">");
		out.println("</div>");
		out.println("</form>");
		out.println("</div>");
		
		out.println("<div class=\"searchbox\">");
		out.println("<form action=\"TestSales\" method=\"get\">");
		out.println("<div class=\"searchinput\">");
		out.println("キーワード：<input type=\"text\" name=\"key\"><br>");
		out.println("</div>");
		out.println("<div class=\"searchbutton\">");
		out.println("<input type=\"submit\" value=\"検索\"><br>");
		out.println("<a class=\"buttonlink\" href=\"TestSales\">一覧に戻る</a>");
		out.println("</div>");
		out.println("</form>");
		out.println("</div>");
		out.println("</div>");
		
		
		out.println("<table border=\"2\">");
		out.println("<tr>");
		out.println("<th>番号</th>");
		out.println("<th>売上金額</th>");
		out.println("<th>担当者</th>");
		out.println("<th>販売内容</th>");
		out.println("</tr>");
		
		for (int i = 0; i < salesResultList.size(); i++) {
			out.println("<tr>");
			out.println("<td>");
			out.println(i+1);
			out.println("</td>");
			for (int j = 0; j < (salesResultList.get(i).length); j++) {
				out.println("<td>");
				out.println(salesResultList.get(i)[j]);
				out.println("</td>");
			}
			out.println("</tr>");
		}
		out.println("</table>");
		
		out.println("<form action=\"TestSales\" method=\"get\">");
		out.println("<div class=\"deletebutton\">");
		out.println("<input type=\"submit\" name=\"mode\" value=\"削除メニューへ\">");
		out.println("</div>");
		out.println("</form>");
		
		out.println("</body>");
		out.println("</html>");
		
	}

}
