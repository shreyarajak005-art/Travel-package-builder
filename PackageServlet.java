package com.travel.servlet;

import com.travel.dao.PackageDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/packages")
public class PackageServlet extends HttpServlet{
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  try{req.setAttribute("packages",new PackageDao().findAll(req.getParameter("search")));req.getRequestDispatcher("/packages.jsp").forward(req,res);}
  catch(Exception e){throw new ServletException(e);}
 }
}
