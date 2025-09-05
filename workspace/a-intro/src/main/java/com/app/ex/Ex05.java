package com.app.ex;

import java.io.IOException;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex05 extends HttpServlet{
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      req.getRequestDispatcher("/ex05.jsp").forward(req, resp);
	   }
 
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	      String id = req.getParameter("id");
	      String password = req.getParameter("password");
	      
	      if (id.equals("test")&&password.equals("1234")) {
		      resp.sendRedirect(req.getContextPath() + "/ex05-result?id=" + id+"&password="+password);
		   		System.out.println("이프문 들어옴");
		   	  }
	      else {
	    	  resp.sendRedirect(req.getContextPath() + "/ex05");
	    	
	      }
	      
	      

//	      ex04result에다가 받아온값을 전달?
	   }
	      
	      
}