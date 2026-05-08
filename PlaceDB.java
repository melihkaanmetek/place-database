/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package place.database;

/**
 *
 * @author melihkaanmetek
 */
// interface that defines the core operations of a place database
// any class implementing this interface must provide all four methods below
// using an interface allows different database implementations to be swapped easily
public interface PlaceDB {
 
    // looks up a place by its zipcode
    // returns the matching Place object if found, null otherwise
    // @param zipcode the zipcode to search for
    public Place lookupByZipcode(String zipcode);
 
    // adds a new place to the database
    // implementations should handle duplicate zipcode cases gracefully
    // @param newPlace the Place object to be added
    public void addPlace(Place newPlace);
 
    // lists all places whose zipcode starts with the given prefix
    // useful for searching places within a region (e.g. all 06xxx zipcodes)
    // @param prefix the zipcode prefix to filter by
    public void listAllPlaces(String prefix);
 
    // calculates the distance between two places identified by zipcode
    // returns -1 if either place is not found or has no location data
    // @param zip1 the first zipcode
    // @param zip2 the second zipcode
    public double distance(String zip1, String zip2);
}
