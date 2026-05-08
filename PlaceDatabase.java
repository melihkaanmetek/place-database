/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package place.database;

import java.util.ArrayList;
/**
 *
 * @author melihkaanmetek
 */

// concrete implementation of the PlaceDB interface
// uses an ArrayList internally to store all the place objects
// supports adding, searching, listing by prefix and distance calculation
public class PlaceDatabase implements PlaceDB {
 
    // internal storage for all places in the database
    // ArrayList was chosen because it allows dynamic resizing as places are added
    private ArrayList<Place> places;
 
    // default constructor - initializes an empty database
    public PlaceDatabase() {
        places = new ArrayList<>();
    }
 
    // copy constructor - creates a new database with copies of the places from another database
    // note: this is a shallow copy of the list itself but shares Place references
    public PlaceDatabase(PlaceDatabase other) {
        this.places = new ArrayList<>(other.places);
    }
 
    // adds a new place to the database
    // first checks for duplicate zipcodes to ensure each zipcode is unique
    @Override
    public void addPlace(Place newPlace) {
        // iterate through all existing places to check for zipcode collisions
        for (Place place : places) {
            // if a place with the same zipcode already exists, reject the addition
            if (place.getZipcode().equals(newPlace.getZipcode())) {
                System.out.println("This zipcode already exists: " + newPlace.getZipcode());
                return; // exit early without adding the duplicate
            }
        }
        // no duplicate found, safe to add the new place to the list
        places.add(newPlace);
        System.out.println("New place added: " + newPlace);
    }
 
    // searches for a place by its exact zipcode and returns the match
    // performs a linear search through the list - O(n) time complexity
    @Override
    public Place lookupByZipcode(String zipcode) {
        // check each place in the database one by one
        for (Place place : places) {
            // exact string match on the zipcode field
            if (place.getZipcode().equals(zipcode)) {
                return place;   // return the matching place immediately
            }
        }
        // no place with the given zipcode was found
        return null;
    }
 
    // prints all places whose zipcode starts with the given prefix
    // useful for browsing places within a geographic region
    @Override
    public void listAllPlaces(String prefix) {
        // iterate through all places and check if their zipcode matches the prefix
        for (Place place : places) {
            // startsWith allows partial matching from the beginning of the zipcode
            if (place.getZipcode().startsWith(prefix)) {
                System.out.println(place);  // print the matching place using its toString
            }
        }
    }
 
    // calculates the distance between two places by their zipcodes
    // both places must be LocatedPlace instances (or subclasses) to have coordinates
    // returns -1 as a sentinel value when distance cannot be calculated
    @Override
    public double distance(String zip1, String zip2) {
        // first look up both places using their zipcodes
        Place place1 = lookupByZipcode(zip1);
        Place place2 = lookupByZipcode(zip2);
 
        // both places must have location data for distance calculation to make sense
        // instanceof check works for LocatedPlace and any class that extends it (like PopulatedPlace)
        if (place1 instanceof LocatedPlace && place2 instanceof LocatedPlace) {
            // cast to LocatedPlace to access the coordinate getters
            double latitude1 = ((LocatedPlace) place1).getLatitude();
            double longitude1 = ((LocatedPlace) place1).getLongitude();
            double latitude2 = ((LocatedPlace) place2).getLatitude();
            double longitude2 = ((LocatedPlace) place2).getLongitude();
 
            // calculate Euclidean distance between the two coordinate pairs
            // note: this is a simplification - real-world distance would use the Haversine formula
            // since the Earth is curved, but Euclidean is acceptable for this assignment
            return Math.sqrt(Math.pow(latitude2 - latitude1, 2) + Math.pow(longitude2 - longitude1, 2));
        }
        // at least one place is missing location data, return sentinel value
        return -1;
    }
}
