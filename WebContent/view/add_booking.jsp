<head>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/styles.css">
</head>
<h2>Add Booking</h2>
<form action="../AddBookingServlet" method="post">
Name: <input type="text" name="name" required><br><br>
Destination: <input type="text" name="destination" required><br><br>
Travel Date: <input type="date" name="date" required><br><br>
Price: <input type="text" name="price" required><br><br>

<button type="submit">Add Booking</button>
</form>