package com.app.ex;

import java.io.IOException;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex03 extends HttpServlet{
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      req.getRequestDispatcher("/ex03.jsp").forward(req, resp);
	   }
	 
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      String frtname = req.getParameter("fruitName");
	      String frtprice = req.getParameter("fruitPrice");
	      
	      
	      
	      resp.sendRedirect(req.getContextPath() + "/ex03-result?fruitName=" + URLEncoder.encode(frtname, "UTF-8") +"&fruitPrice="+URLEncoder.encode(frtprice, "UTF-8"));
	   }
	      
	      
}
	 

