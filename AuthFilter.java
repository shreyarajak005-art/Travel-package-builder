package com.travel.filter;
import com.travel.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns={"/book","/bookings","/admin"})
public class AuthFilter implements Filter{
 public void doFilter(ServletRequest a,ServletResponse b,FilterChain c)throws IOException,ServletException{
  HttpServletRequest r=(HttpServletRequest)a;HttpServletResponse s=(HttpServletResponse)b;
  HttpSession x=r.getSession(false);User u=x==null?null:(User)x.getAttribute("user");
  if(u==null){s.sendRedirect(r.getContextPath()+"/login");return;}c.doFilter(a,b);
 }
}
