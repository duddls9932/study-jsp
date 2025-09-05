package com.app.ex;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex04Result extends HttpServlet{
	
	   protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		   	  String address = req.getParameter("address");
//		   	  ex04.jav에서 address를받아와서 변수에넣음
		   	  String name= "";
		   	  System.out.println(address);
		   	  
		   	  if(address.equals("경기도")) {
		   		   name="남양주시";
		   	  }
		   	  if(address.equals("서울")) {
		   		   name="강남구";
		   	  }
		   	System.out.println(name);
	

		      
		      req.setAttribute("address",name);
//		      req.setAttribute("frtprice", frtprice);
//		      req.setAttribute("result", result);
		      req.getRequestDispatcher("/ex04-result.jsp").forward(req, resp);
		   }

}