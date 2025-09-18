package com;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/calculate")
public class calculator extends HttpServlet {
@Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int num1=Integer.parseInt(req.getParameter("num1"));
	int num2=Integer.parseInt(req.getParameter("num2"));
String operation=req.getParameter("operation");
switch(operation)
{
case "add":
{
	resp.getWriter().print("<h1 align='center'> The sum is " + (num1+num2) + "</h1>");
	break;
}
case "difference":
{
	resp.getWriter().print("<h1 align='center'> The sum is " + (num1-num2) + "</h1>");
	break;
}
case "product":
{
	resp.getWriter().print("<h1 align='center'> The sum is " + (num1*num2) + "</h1>");
	break;
}
case "divide":
{
	resp.getWriter().print("<h1 align='center'> The sum is " + (num1/num2) + "</h1>");
	break;
}

}

}
}
