/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package place.database;

/**
 *
 * @author melihkaanmetek
 */
// extends LocatedPlace by adding population information
// represents the most detailed type of place in the inheritance hierarchy
// inherits zipcode, town, state, latitude and longitude from its parent classes
public class PopulatedPlace extends LocatedPlace {
    // total number of people living at this place
    private int population;
 
    // default constructor - creates a placeholder populated place
    // explicitly calls the parent default constructor to ensure all inherited fields are initialized
    public PopulatedPlace() {
        super();    // explicitly call LocatedPlace's default constructor
        population = 0;
    }
 
    // parameterized constructor - creates a fully-defined populated place
    // passes the location info to the parent constructor and stores the population locally
    public PopulatedPlace(String zipcode, String town, String state, double latitude, double longitude, int population) {
        super(zipcode, town, state, latitude, longitude);   // initialize all inherited fields
        this.population = population;
    }
 
    // copy constructor - creates an independent copy of an existing populated place
    // calls the parent copy constructor to handle the inherited fields correctly
    public PopulatedPlace(PopulatedPlace other) {
        super(other);   // copy the inherited fields through the parent's copy constructor
        this.population = other.population;
    }
 
    // returns the population count
    public int getPopulation() {
        return population;
    }
 
    // updates the population count
    // useful when census data is updated or corrected
    public void setPopulation(int population) {
        this.population = population;
    }
 
    // extends the parent's toString output by appending population information
    // ensures all fields from all three classes appear in the final output
    @Override
    public String toString() {
        return super.toString() + " Population: " + population;
    }
}
