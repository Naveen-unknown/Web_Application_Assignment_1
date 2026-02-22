<%@ page import="java.util.*,com.travel.model.Booking" %>
<head>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/styles.css">
</head>
<h2>All Bookings</h2>
<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Destination</th><th>Date</th><th>Price</th><th>Delete</th>
</tr>
<%
List<Booking> list = (List<Booking>)request.getAttribute("list");
if(list!=null){
for(Booking b:list){
%>
<tr>
<td><%=b.getBookingid()%></td>
<td><%=b.getCustomername()%></td>
<td><%=b.getDestination()%></td>
<td><%=b.getTraveldate()%></td>
<td><%=b.getPackageprice()%></td>
<td>
<a href="<%=request.getContextPath()%>/DeleteBookingServlet?id=<%=b.getBookingid()%>">
Delete
</a>
</td>
<td>
<a href="<%=request.getContextPath()%>/UpdateBookingServlet?id=<%=b.getBookingid()%>">
Update
</a>
</td>
</tr>
<% }} %>
</table>
<br>
<a href="index.jsp">Back</a>