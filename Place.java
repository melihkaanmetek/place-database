/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package place.database;

/**
 *
 * @author melihkaanmetek
 */

// represents a basic geographical place identified by zipcode, town and state
// this is the base class of the inheritance hierarchy
// LocatedPlace and PopulatedPlace extend this class to add more specific data
public class Place {
    // unique zipcode that identifies this place
    private String zipcode;
    // name of the town this place belongs to
    private String town;
    // state abbreviation (e.g. "CA", "NY")
    private String state;
 
    // default constructor - creates a placeholder place with dummy values
    // useful when we need a Place object before the real data is available
    public Place() {
        zipcode = "000";
        town = "Nowhere";
        state = "Nowhere";
    }
 
    // parameterized constructor - creates a place with the given identifying info
    // this is the main constructor used when adding real places to the database
    public Place(String zipcode, String town, String state) {
        this.zipcode = zipcode;
        this.town = town;
        this.state = state;
    }
 
    // copy constructor - creates a new place that is an independent copy of another
    // prevents data leak by avoiding shared references between objects
    public Place(Place other) {
        this.zipcode = other.zipcode;
        this.town = other.town;
        this.state = other.state;
    }
 
    // returns the zipcode of this place
    public String getZipcode() {
        return zipcode;
    }
 
    // updates the zipcode of this place
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }
 
    // returns the town name
    public String getTown() {
        return town;
    }
 
    // updates the town name
    public void setTown(String town) {
        this.town = town;
    }
 
    // returns the state abbreviation
    public String getState() {
        return state;
    }
 
    // updates the state abbreviation
    public void setState(String state) {
        this.state = state;
    }
 
    // returns a readable representation of the place's identifying information
    // overridden in subclasses to include additional fields like coordinates and population
    @Override
    public String toString() {
        return "Zipcode : " + zipcode + " Town : " + town + " State : " + state;
    }
}
