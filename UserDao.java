package com.travel.dao;

import com.travel.model.User;
import com.travel.util.Db;
import com.travel.util.PasswordUtil;
import java.sql.*;

public class UserDao {
    public boolean exists(String email) throws SQLException {
        String sql="SELECT user_id FROM users WHERE email=?";
        try(Connection c=Db.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);
            try(ResultSet r=p.executeQuery()){return r.next();}
        }
    }

    public long register(String name,String email,String password) throws SQLException {
        String sql="INSERT INTO users(full_name,email,password_hash) VALUES(?,?,?)";
        try(Connection c=Db.getConnection();
            PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            p.setString(1,name); p.setString(2,email); p.setString(3,PasswordUtil.hash(password));
            p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next()) return r.getLong(1);}
        }
        throw new SQLException("Could not create user.");
    }

    public User login(String email,String password) throws SQLException {
        String sql="SELECT user_id,full_name,email,password_hash,role FROM users WHERE email=?";
        try(Connection c=Db.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);
            try(ResultSet r=p.executeQuery()){
                if(!r.next() || !PasswordUtil.matches(password,r.getString("password_hash"))) return null;
                return new User(r.getLong(1),r.getString(2),r.getString(3),r.getString(5));
            }
        }
    }
}
