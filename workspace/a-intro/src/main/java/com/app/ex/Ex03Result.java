package com.app.ex;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex03Result extends HttpServlet{
	
	   protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		   	  String frtname = req.getParameter("fruitName");
		   	  String frtprice = req.getParameter("fruitPrice");
		   	
	
		      System.out.println(frtname);
		      ;
		      
		      req.setAttribute("frtname",frtname);
		      req.setAttribute("frtprice", frtprice);
//		      req.setAttribute("result", result);
		      req.getRequestDispatcher("/ex03-result.jsp").forward(req, resp);
		   }

}