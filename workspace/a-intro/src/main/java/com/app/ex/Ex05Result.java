package com.app.ex;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex05Result extends HttpServlet{

	
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	   	  String id = req.getParameter("id");
	   	  String password = req.getParameter("password");
	   	  String loginMessage="test님환영합니다";
	   	  System.out.println(id);
	   	  System.out.println(password);
	   	  
	   	  if (id.equals("test")&&password.equals("1234")) {
	   		
	   		System.out.println("이프문 들어옴");
	   	  }
	   	req.setAttribute("loginmessage",loginMessage);
	   	req.getRequestDispatcher("/ex05-result.jsp").forward(req, resp);
}
	 
	 
}
