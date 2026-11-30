package com.travel.dao;

import com.travel.model.TravelPackage;
import com.travel.util.Db;
import java.sql.*;
import java.util.*;

public class PackageDao {
    private TravelPackage map(ResultSet r)throws SQLException{
        return new TravelPackage(r.getLong("package_id"),r.getString("title"),r.getString("destination"),
          r.getString("description"),r.getInt("duration_days"),r.getBigDecimal("price"),
          r.getString("image_url"),r.getInt("available_seats"));
    }

    public List<TravelPackage> findAll(String search)throws SQLException{
        List<TravelPackage> list=new ArrayList<>();
        String sql="SELECT * FROM travel_packages WHERE active=TRUE AND (title LIKE ? OR destination LIKE ?) ORDER BY package_id DESC";
        try(Connection c=Db.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            String q="%"+(search==null?"":search.trim())+"%";
            p.setString(1,q);p.setString(2,q);
            try(ResultSet r=p.executeQuery()){while(r.next())list.add(map(r));}
        }
        return list;
    }

    public TravelPackage find(long id)throws SQLException{
        String sql="SELECT * FROM travel_packages WHERE package_id=? AND active=TRUE";
        try(Connection c=Db.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setLong(1,id);
            try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}
        }
    }

    public long create(String title,String destination,String description,int days,java.math.BigDecimal price,int seats,String image)throws SQLException{
        String sql="INSERT INTO travel_packages(title,destination,description,duration_days,price,image_url,max_people,available_seats) VALUES(?,?,?,?,?,?,?,?)";
        try(Connection c=Db.getConnection();PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            p.setString(1,title);p.setString(2,destination);p.setString(3,description);p.setInt(4,days);
            p.setBigDecimal(5,price);p.setString(6,image);p.setInt(7,seats);p.setInt(8,seats);p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getLong(1);}
        }
        throw new SQLException("Package creation failed.");
    }

    public void delete(long id)throws SQLException{
        try(Connection c=Db.getConnection();PreparedStatement p=c.prepareStatement("UPDATE travel_packages SET active=FALSE WHERE package_id=?")){
            p.setLong(1,id);p.executeUpdate();
        }
    }
}
