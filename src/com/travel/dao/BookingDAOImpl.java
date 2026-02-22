package com.travel.dao;

import java.sql.*;
import java.util.*;
import com.travel.model.Booking;
import com.travel.util.DBConnection;

public class BookingDAOImpl implements BookingDAO {
    Connection con = DBConnection.getConnection();
    public void addBooking(Booking b){
    	 try{
    	  PreparedStatement ps=con.prepareStatement(
    	   "insert into bookings(customername,destination,traveldate,packageprice) values(?,?,?,?)");
    	  ps.setString(1,b.getCustomername());
    	  ps.setString(2,b.getDestination());
    	  ps.setString(3,b.getTraveldate());
    	  ps.setDouble(4,b.getPackageprice());
    	  ps.executeUpdate();
    	  System.out.println("DB Inserted");   
    	 }catch(Exception e){ e.printStackTrace(); }
    	}
    public List<Booking> getBookings(){
        List<Booking> list=new ArrayList<>();
        try{
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from bookings");
            while(rs.next()){
                list.add(new Booking(rs.getInt(1),rs.getString(2),
                rs.getString(3),rs.getString(4),rs.getDouble(5)));
            }
        }catch(Exception e){ e.printStackTrace(); }
        return list;
    }
    public void updateBooking(Booking b){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
            "update bookings set customername=?, destination=?, traveldate=?, packageprice=? where bookingid=?");
            ps.setString(1, b.getCustomername());
            ps.setString(2, b.getDestination());
            ps.setString(3, b.getTraveldate());
            ps.setDouble(4, b.getPackageprice());
            ps.setInt(5, b.getBookingid());
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void deleteBooking(int id){
        try{
            PreparedStatement ps=con.prepareStatement("delete from bookings where bookingid=?");
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace(); }
    }
    public Booking getBookingById(int id){
        Booking b = null;
        try{
            PreparedStatement ps = con.prepareStatement(
            "select * from bookings where bookingid=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                b = new Booking(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getDouble(5)
                );
            }
        }catch(Exception e){ e.printStackTrace(); }
        return b;
    }
}