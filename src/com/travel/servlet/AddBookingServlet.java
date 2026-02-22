package com.travel.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.travel.dao.*;
import com.travel.model.Booking;

public class AddBookingServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)
 throws ServletException,IOException{
  try{
   String name=req.getParameter("name");
   String dest=req.getParameter("destination");
   String date=req.getParameter("date");
   double price=Double.parseDouble(req.getParameter("price"));
   System.out.println("INSERT: "+name);   
   BookingDAO dao=new BookingDAOImpl();
   dao.addBooking(new Booking(0,name,dest,date,price));
   res.sendRedirect("ViewBookingServlet");
  }catch(Exception e){
   e.printStackTrace();
  }
 }
}