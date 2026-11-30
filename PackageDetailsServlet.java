package com.travel.servlet;

import com.travel.dao.PackageDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/package")
public class PackageDetailsServlet extends HttpServlet{
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  try{
   long id=Long.parseLong(req.getParameter("id"));
   req.setAttribute("pkg",new PackageDao().find(id));
   req.getRequestDispatcher("/package-details.jsp").forward(req,res);
  }catch(Exception e){throw new ServletException(e);}
 }
}
