<%@ page import="com.travel.model.Booking" %>
<%
Booking b = (Booking)request.getAttribute("booking");
%>
<head>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/styles.css">
</head>
<form action="<%=request.getContextPath()%>/UpdateBookingServlet" method="post">
<input type="hidden" name="id" value="<%=b.getBookingid()%>">
Name: <input type="text" name="name" value="<%=b.getCustomername()%>"><br>
Destination: <input type="text" name="destination" value="<%=b.getDestination()%>"><br>
Date: <input type="date" name="date" value="<%=b.getTraveldate()%>"><br>
Price: <input type="text" name="price" value="<%=b.getPackageprice()%>"><br>
<input type="submit" value="Update Booking">
</form>