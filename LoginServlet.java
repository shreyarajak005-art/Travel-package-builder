package com.travel.servlet;

import com.travel.dao.UserDao;
import com.travel.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
        String email=req.getParameter("email"),password=req.getParameter("password");
        try{
            User u=new UserDao().login(email==null?"":email.trim().toLowerCase(),password==null?"":password);
            if(u==null){req.setAttribute("error","Invalid email or password.");req.getRequestDispatcher("/login.jsp").forward(req,res);return;}
            HttpSession old=req.getSession(false);if(old!=null)old.invalidate();
            HttpSession s=req.getSession(true);s.setMaxInactiveInterval(1800);s.setAttribute("user",u);
            res.sendRedirect(req.getContextPath()+"/packages");
        }catch(Exception e){throw new ServletException(e);}
    }
}
