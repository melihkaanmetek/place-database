/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package place.database;

/**
 *
 * @author melihkaanmetek
 */
// extends Place by adding geographical coordinates (latitude and longitude)
// useful when we need to calculate distances or position places on a map
public class LocatedPlace extends Place {
    // latitude coordinate of the place (north-south position)
    private double latitude;
    // longitude coordinate of the place (east-west position)
    private double longitude;
 
    // default constructor - creates a placeholder location at coordinates (0, 0)
    // calls the parent default constructor implicitly to initialize zipcode, town and state
    public LocatedPlace() {
        latitude = 0;
        longitude = 0;
    }
 
    // parameterized constructor - creates a fully-defined located place
    // forwards the basic place info to the parent constructor using super()
    public LocatedPlace(String zipcode, String town, String state, double latitude, double longitude) {
        super(zipcode, town, state);    // initialize the inherited fields first
        this.latitude = latitude;
        this.longitude = longitude;
    }
 
    // copy constructor - creates an independent copy of an existing located place
    // calls the parent copy constructor to copy zipcode, town and state correctly
    public LocatedPlace(LocatedPlace other) {
        super(other);   // copy the inherited fields through the parent's copy constructor
        // fixed bug: previously was "this.latitude = latitude" which referenced
        // the field itself instead of the other object's value, so the copy was incorrect
        this.latitude = other.latitude;
        this.longitude = other.longitude;
    }
 
    // returns the latitude coordinate
    public double getLatitude() {
        return latitude;
    }
 
    // updates the latitude coordinate
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
 
    // returns the longitude coordinate
    public double getLongitude() {
        return longitude;
    }
 
    // updates the longitude coordinate
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
 
    // extends the parent's toString output by appending coordinate information
    // calls super.toString() to keep the formatting consistent across all subclasses
    @Override
    public String toString() {
        return super.toString() + ", Latitude : " + latitude + ", Longitude : " + longitude;
    }
}
