package com.mycompany.airlinereservationsystem.model;

/**
 * Plain data object representing one row from the bookings table (joined).
 */
public class Booking {
    private int    bookingId;
    private String pnr;
    private int    passengerId;
    private int    flightId;
    private int    seatId;
    private String seatNo;       // joined from seats
    private String seatClass;
    private String status;       // Pending / Confirmed / Cancelled
    private String bookingDate;
    private double totalFare;

    // Joined flight fields (for display)
    private String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;
    private String arrivalTime;

    public Booking() {}

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getBookingId()     { return bookingId; }
    public String getPnr()           { return pnr; }
    public int    getPassengerId()   { return passengerId; }
    public int    getFlightId()      { return flightId; }
    public int    getSeatId()        { return seatId; }
    public String getSeatNo()        { return seatNo; }
    public String getSeatClass()     { return seatClass; }
    public String getStatus()        { return status; }
    public String getBookingDate()   { return bookingDate; }
    public double getTotalFare()     { return totalFare; }
    public String getFlightNumber()  { return flightNumber; }
    public String getOrigin()        { return origin; }
    public String getDestination()   { return destination; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime()   { return arrivalTime; }

    // ── Setters ───────────────────────────────────────────────────────────────
    public void setBookingId(int v)      { bookingId = v; }
    public void setPnr(String v)         { pnr = v; }
    public void setPassengerId(int v)    { passengerId = v; }
    public void setFlightId(int v)       { flightId = v; }
    public void setSeatId(int v)         { seatId = v; }
    public void setSeatNo(String v)      { seatNo = v; }
    public void setSeatClass(String v)   { seatClass = v; }
    public void setStatus(String v)      { status = v; }
    public void setBookingDate(String v) { bookingDate = v; }
    public void setTotalFare(double v)   { totalFare = v; }
    public void setFlightNumber(String v){ flightNumber = v; }
    public void setOrigin(String v)      { origin = v; }
    public void setDestination(String v) { destination = v; }
    public void setDepartureTime(String v){ departureTime = v; }
    public void setArrivalTime(String v) { arrivalTime = v; }
}
