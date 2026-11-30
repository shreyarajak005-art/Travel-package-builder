package com.travel.servlet;

import com.travel.dao.UserDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
        String name=val(req.getParameter("name")),email=val(req.getParameter("email")).toLowerCase(),p=req.getParameter("password");
        if(name.length()<2 || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") || p==null || p.length()<8){
            req.setAttribute("error","Enter valid details. Password must be at least 8 characters.");
            req.getRequestDispatcher("/register.jsp").forward(req,res);return;
        }
        try{
            UserDao d=new UserDao();
            if(d.exists(email)){req.setAttribute("error","Email is already registered.");req.getRequestDispatcher("/register.jsp").forward(req,res);return;}
            d.register(name,email,p);res.sendRedirect(req.getContextPath()+"/login?registered=1");
        }catch(Exception e){throw new ServletException(e);}
    }
    private String val(String s){return s==null?"":s.trim();}
}
