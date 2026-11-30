package com.travel.servlet;
import com.travel.model.User;
import com.travel.util.Db;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/bookings")
public class BookingListServlet extends HttpServlet{
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
  User u=(User)req.getSession().getAttribute("user");
  List<Map<String,Object>> rows=new ArrayList<>();
  String sql="SELECT b.booking_id,p.title,p.destination,b.travel_date,b.travelers,b.total_amount,b.status FROM bookings b JOIN travel_packages p ON p.package_id=b.package_id WHERE b.user_id=? ORDER BY b.booking_id DESC";
  try(Connection c=Db.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   p.setLong(1,u.getId());try(ResultSet r=p.executeQuery()){while(r.next()){Map<String,Object> m=new HashMap<>();m.put("id",r.getLong(1));m.put("title",r.getString(2));m.put("destination",r.getString(3));m.put("date",r.getDate(4));m.put("travelers",r.getInt(5));m.put("total",r.getBigDecimal(6));m.put("status",r.getString(7));rows.add(m);}}
   req.setAttribute("bookings",rows);req.getRequestDispatcher("/bookings.jsp").forward(req,res);
  }catch(Exception e){throw new ServletException(e);}
 }
}
