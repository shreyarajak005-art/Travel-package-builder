package com.travel.servlet;

import com.travel.dao.BookingDao;
import com.travel.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/book")
public class BookServlet extends HttpServlet{
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  User u=(User)req.getSession().getAttribute("user");
  try{
   long pid=Long.parseLong(req.getParameter("packageId"));
   int travelers=Integer.parseInt(req.getParameter("travelers"));
   Date date=Date.valueOf(req.getParameter("travelDate"));
   long id=new BookingDao().create(u.getId(),pid,date,travelers);
   res.sendRedirect(req.getContextPath()+"/bookings?success="+id);
  }catch(Exception e){
   req.setAttribute("error",e.getMessage());req.getRequestDispatcher("/book.jsp").forward(req,res);
  }
 }
}
