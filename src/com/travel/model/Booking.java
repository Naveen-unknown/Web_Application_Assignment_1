package com.travel.model;

public class Booking {
    private int bookingid;
    private String customername,destination,traveldate;
    private double packageprice;
    public Booking(){}
    public Booking(int id,String name,String dest,String date,double price){
        bookingid=id; customername=name; destination=dest;
        traveldate=date; packageprice=price;
    }
    public int getBookingid(){ 
    	return bookingid; 
    }
    public void setBookingid(int id){ 
    	bookingid=id; 
    }
    public String getCustomername(){ 
    	return customername; 
    }
    public void setCustomername(String n){
    	customername=n; 
    }
    public String getDestination(){ 
    	return destination;
    }
    public void setDestination(String d){ 
    	destination=d; 
    }
    public String getTraveldate(){ 
    	return traveldate; 
    }
    public void setTraveldate(String d){ 
    	traveldate=d; 
    }
    public double getPackageprice(){ 
    	return packageprice;
    }
    public void setPackageprice(double p){ 
    	packageprice=p;
    }
}