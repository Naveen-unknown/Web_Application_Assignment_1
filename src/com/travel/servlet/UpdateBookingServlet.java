package com.travel.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import com.travel.dao.*;
import com.travel.model.Booking;

public class UpdateBookingServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        BookingDAO dao = new BookingDAOImpl();
        Booking b = dao.getBookingById(id);
        req.setAttribute("booking", b);
        req.getRequestDispatcher("view/update_booking.jsp").forward(req, res);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String destination = req.getParameter("destination");
        String date = req.getParameter("date");
        double price = Double.parseDouble(req.getParameter("price"));
        Booking b = new Booking(id, name, destination, date, price);
        BookingDAO dao = new BookingDAOImpl();
        dao.updateBooking(b);
        res.sendRedirect("ViewBookingServlet");
    }
}