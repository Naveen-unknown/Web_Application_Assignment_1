package com.travel.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.travel.dao.*;

public class DeleteBookingServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)
 throws ServletException,IOException{
  new BookingDAOImpl().deleteBooking(Integer.parseInt(req.getParameter("id")));
  res.sendRedirect("ViewBookingServlet");
 }
}