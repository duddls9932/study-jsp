package com.app.ex;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex02Result extends HttpServlet{
	
	   protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		   	  String num1 = req.getParameter("number1");
		   	  String num2 = req.getParameter("number2");
		   	
		      int number1 = Integer.parseInt(num1);
		      int number2 = Integer.parseInt(num2);
		      System.out.println(number1);
		      int result = (number1+number2);
		      
		      req.setAttribute("num1", num1);
		      req.setAttribute("num2", num2);
		      req.setAttribute("result", result);
		      req.getRequestDispatcher("/ex02-result.jsp").forward(req, resp);
		   }

}
