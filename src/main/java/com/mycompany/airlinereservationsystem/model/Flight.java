package com.mycompany.airlinereservationsystem.model;

/**
 * Plain data object representing one row from the flights table.
 */
public class Flight {
    private int    flightId;
    private String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;   // "yyyy-MM-dd HH:mm"
    private String arrivalTime;
    private int    aircraftId;
    private String aircraftModel;   // joined from aircraft table (display only)
    private String status;          // Scheduled / Delayed / Cancelled / Departed / Arrived
    private double baseFare;

    public Flight() {}

    public Flight(int flightId, String flightNumber, String origin, String destination,
                  String departureTime, String arrivalTime, int aircraftId,
                  String aircraftModel, String status, double baseFare) {
        this.flightId       = flightId;
        this.flightNumber   = flightNumber;
        this.origin         = origin;
        this.destination    = destination;
        this.departureTime  = departureTime;
        this.arrivalTime    = arrivalTime;
        this.aircraftId     = aircraftId;
        this.aircraftModel  = aircraftModel;
        this.status         = status;
        this.baseFare       = baseFare;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getFlightId()       { return flightId; }
    public String getFlightNumber()   { return flightNumber; }
    public String getOrigin()         { return origin; }
    public String getDestination()    { return destination; }
    public String getDepartureTime()  { return departureTime; }
    public String getArrivalTime()    { return arrivalTime; }
    public int    getAircraftId()     { return aircraftId; }
    public String getAircraftModel()  { return aircraftModel; }
    public String getStatus()         { return status; }
    public double getBaseFare()       { return baseFare; }

    // ── Setters ───────────────────────────────────────────────────────────────
    public void setFlightId(int v)          { this.flightId       = v; }
    public void setFlightNumber(String v)   { this.flightNumber   = v; }
    public void setOrigin(String v)         { this.origin         = v; }
    public void setDestination(String v)    { this.destination    = v; }
    public void setDepartureTime(String v)  { this.departureTime  = v; }
    public void setArrivalTime(String v)    { this.arrivalTime    = v; }
    public void setAircraftId(int v)        { this.aircraftId     = v; }
    public void setAircraftModel(String v)  { this.aircraftModel  = v; }
    public void setStatus(String v)         { this.status         = v; }
    public void setBaseFare(double v)       { this.baseFare       = v; }

    /** Used by JComboBox and table renderers. */
    @Override
    public String toString() {
        return flightNumber + "  " + origin + " → " + destination + "  (" + departureTime + ")";
    }
}
