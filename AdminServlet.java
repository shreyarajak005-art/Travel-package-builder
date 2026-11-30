package com.travel.servlet;

import com.travel.dao.PackageDao;
import com.travel.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet{
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  requireAdmin(req,res);req.getRequestDispatcher("/admin.jsp").forward(req,res);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  requireAdmin(req,res);
  try{
   String action=req.getParameter("action");
   PackageDao d=new PackageDao();
   if("create".equals(action)){
    d.create(req.getParameter("title"),req.getParameter("destination"),req.getParameter("description"),
      Integer.parseInt(req.getParameter("days")),new BigDecimal(req.getParameter("price")),
      Integer.parseInt(req.getParameter("seats")),req.getParameter("image"));
   } else if("delete".equals(action)) d.delete(Long.parseLong(req.getParameter("id")));
   res.sendRedirect(req.getContextPath()+"/admin");
  }catch(Exception e){throw new ServletException(e);}
 }
 private void requireAdmin(HttpServletRequest req,HttpServletResponse res)throws IOException{
  User u=(User)req.getSession().getAttribute("user");
  if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  if(!"ADMIN".equals(u.getRole()))res.sendError(403,"Admin access required.");
 }
}
