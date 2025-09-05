package com.app.ex;

import java.io.IOException;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex04 extends HttpServlet{
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      req.getRequestDispatcher("/ex04.jsp").forward(req, resp);
	   }
//	 ex04에서 정보를 가져오겠다 ?
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      String address = req.getParameter("address");
//	      address<라는 변수에 04.jsp에서 받아온 값을 넣음
	      
	      
	      
	      resp.sendRedirect(req.getContextPath() + "/ex04-result?address=" + URLEncoder.encode(address, "UTF-8"));
//	      ex04result에다가 받아온값을 전달?
	   }
	      
	      
}