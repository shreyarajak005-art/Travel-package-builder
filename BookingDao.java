package com.travel.dao;

import com.travel.util.Db;
import java.sql.*;
import java.math.BigDecimal;

public class BookingDao {
    public long create(long userId,long packageId,Date travelDate,int travelers)throws SQLException{
        try(Connection c=Db.getConnection()){
            c.setAutoCommit(false);
            try{
                String lock="SELECT price,available_seats FROM travel_packages WHERE package_id=? AND active=TRUE FOR UPDATE";
                BigDecimal price; int seats;
                try(PreparedStatement p=c.prepareStatement(lock)){
                    p.setLong(1,packageId);
                    try(ResultSet r=p.executeQuery()){
                        if(!r.next()) throw new SQLException("Package not found.");
                        price=r.getBigDecimal(1); seats=r.getInt(2);
                    }
                }
                if(travelers<1 || travelers>seats) throw new SQLException("Not enough seats.");
                BigDecimal total=price.multiply(BigDecimal.valueOf(travelers));

                String ins="INSERT INTO bookings(user_id,package_id,booking_date,travel_date,travelers,total_amount) VALUES(?,?,CURRENT_DATE,?,?,?)";
                long id;
                try(PreparedStatement p=c.prepareStatement(ins,Statement.RETURN_GENERATED_KEYS)){
                    p.setLong(1,userId);p.setLong(2,packageId);p.setDate(3,travelDate);p.setInt(4,travelers);p.setBigDecimal(5,total);p.executeUpdate();
                    try(ResultSet r=p.getGeneratedKeys()){r.next();id=r.getLong(1);}
                }
                try(PreparedStatement p=c.prepareStatement("UPDATE travel_packages SET available_seats=available_seats-? WHERE package_id=?")){
                    p.setInt(1,travelers);p.setLong(2,packageId);p.executeUpdate();
                }
                c.commit(); return id;
            }catch(Exception e){c.rollback(); if(e instanceof SQLException)throw (SQLException)e; throw new SQLException(e);}
        }
    }
}
