/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package place.database;

import java.util.Scanner;
/**
 *
 * @author melihkaanmetek
 */

// console-based user interface for interacting with a PlaceDB
// presents a menu-driven interface where users can add places, search and calculate distances
public class PDConsoleIO {
 
    // reference to the database that this UI operates on
    // assigned in processCommands() rather than the constructor for flexibility
    private PlaceDB theDatabase = null;
 
    // scanner used for reading all user input from the console
    private Scanner input = null;
 
    // default constructor - initializes the scanner for reading from standard input
    public PDConsoleIO() {
        input = new Scanner(System.in);
    }
 
    // main loop that displays the menu and processes user commands
    // continues until the user chooses to exit
    // (this method was provided by the instructor as a starting point)
    public void processCommands(PlaceDB thePlaceDatabase) {
        // labels for each menu option, displayed to the user
        String[] commands = {
            "Add Place",                            // option 1: add a new place to the database
            "Look Up by Zipcode",                   // option 2: search for a place by zipcode
            "List All Places by Zipcode Prefix",    // option 3: list all places matching a prefix
            "Distance Between Zipcodes",            // option 4: calculate distance between two places
            "Exit"                                  // option 5: quit the program
        };
 
        // store the database reference so other methods can access it
        theDatabase = thePlaceDatabase;
        int choice;
 
        // main interaction loop - keeps running until user picks Exit
        do {
            // display the menu options to the user
            for (int i = 0; i < commands.length; i++) {
                System.out.println("Select " + (i + 1) + ": " + commands[i]);
            }
            // read the user's menu choice
            choice = input.nextInt();
            input.nextLine();   // consume the leftover newline character
 
            // dispatch to the appropriate handler based on the user's choice
            switch (choice) {
                case 1:
                    doAddPlace();   // call the add place handler
                    break;
                case 2:
                    doLookupByZipcode();    // call the zipcode lookup handler
                    break;
                case 3:
                    doListAllPlaces();  // call the prefix listing handler
                    break;
                case 4:
                    doDistance();   // call the distance calculation handler
                    break;
                case 5:
                    break;  // exit case - the loop condition will catch this and terminate
                default:
                    // user entered a number outside the valid range
                    System.out.println("*** Invalid choice " + choice + " - try again!");
            }
        }
        // fixed bug: was "choice != commands.length - 1" which evaluates to 4
        // but the Exit option is index 5, so the loop never actually exited
        // now correctly checks against commands.length which is 5
        while (choice != commands.length);
 
        System.exit(0); // terminate the program cleanly
    }
 
    // handles the "Add Place" menu option
    // collects user input step by step and creates the appropriate Place subclass
    // depending on which fields the user chose to provide
    private void doAddPlace() {
        // collect the basic location info first - these are required for any place
        System.out.println("Enter zipcode:");
        String zipcode = input.nextLine();
        System.out.println("Enter town name:");
        String town = input.nextLine();
        System.out.println("Enter state abbreviation:");
        String state = input.nextLine();
 
        // coordinates are optional - user can type "None" to skip them
        System.out.println("Enter latitude (leave None if unknown):");
        String latitudeInput = input.nextLine();
        System.out.println("Enter longitude (leave None if unknown):");
        String longitudeInput = input.nextLine();
 
        // parse the latitude input, defaulting to 0 when "None" is entered
        // the value 0 is used as a sentinel to detect missing coordinate data
        double latitude;
        if (latitudeInput.equals("None")) {
            latitude = 0;
        } else {
            latitude = Double.parseDouble(latitudeInput);
        }
 
        // parse the longitude input the same way
        double longitude;
        if (longitudeInput.equals("None")) {
            longitude = 0;
        } else {
            longitude = Double.parseDouble(longitudeInput);
        }
 
        // decide which type of Place subclass to create based on the data we have
        if (latitude == 0 && longitude == 0) {
            // no coordinate data provided, create a basic Place with just zipcode/town/state
            Place newPlace = new Place(zipcode, town, state);
            theDatabase.addPlace(newPlace);
        } else if (latitude != 0 && longitude != 0) {
            // coordinates were provided, ask if population data is also available
            System.out.println("Enter population (leave None if unknown):");
            String popInput = input.nextLine();
 
            if (popInput.equals("None")) {
                // coordinates but no population - create a LocatedPlace
                LocatedPlace newLocatedPlace = new LocatedPlace(zipcode, town, state, latitude, longitude);
                theDatabase.addPlace(newLocatedPlace);
            } else {
                // all data available - create the most specific type, PopulatedPlace
                int population = Integer.parseInt(popInput);
                PopulatedPlace newPopulatedPlace = new PopulatedPlace(zipcode, town, state, latitude, longitude, population);
                theDatabase.addPlace(newPopulatedPlace);
            }
        }
    }
 
    // handles the "Look Up by Zipcode" menu option
    // (this method was provided by the instructor as a starting point)
    private void doLookupByZipcode() {
        // ask the user for the zipcode they want to search for
        System.out.println("Enter zipcode");
        String theZip = input.nextLine();
 
        // empty input is treated as a cancel - just return without doing anything
        if (theZip.equals("")) {
            return;
        }
        // delegate the actual lookup to the database
        Place p = theDatabase.lookupByZipcode(theZip);
        if (p != null) {
            // zipcode found - print the place details using its toString
            System.out.println(p.toString());
        } else {
            // no place with that zipcode exists in the database
            System.out.println("No such zipcode");
        }
    }
 
    // handles the "List All Places by Zipcode Prefix" menu option
    // (this method was provided by the instructor as a starting point)
    private void doListAllPlaces() {
        // ask the user for the prefix to filter zipcodes by
        System.out.println("Enter zipcode prefix");
        String prefix = input.nextLine();
 
        // empty input cancels the operation
        if (prefix.equals("")) {
            return;
        }
        // delegate the listing to the database
        theDatabase.listAllPlaces(prefix);
    }
 
    // handles the "Distance Between Zipcodes" menu option
    // collects two zipcodes from the user and reports the distance between them
    private void doDistance() {
        System.out.println("Enter two zipcodes");
 
        // get the first zipcode
        String zip1 = input.nextLine();
        if (zip1.equals("")) {
            return; // cancel if input is empty
        }
 
        // get the second zipcode
        String zip2 = input.nextLine();
        if (zip2.equals("")) {
            return; // cancel if input is empty
        }
 
        // ask the database to calculate the distance
        double distance = theDatabase.distance(zip1, zip2);
        if (distance != -1) {
            // valid distance was returned - display it
            System.out.println("Distance: " + distance);
        } else {
            // -1 means at least one of the places had no location data
            System.out.println("Location data not available...");
        }
    }
 
    // entry point - tests each class and then launches the interactive console
    public static void main(String args[]) {
        // ===== test the Place class =====
        Place place = new Place("12345", "Duzce", "DZC");
        System.out.println("Initial Place: " + place.toString());
        System.out.println("------------------------------------------------------------------");
 
        // verify each getter returns the value set in the constructor
        System.out.println("Zipcode: " + place.getZipcode());
        System.out.println("Town: " + place.getTown());
        System.out.println("State: " + place.getState());
        System.out.println("---------------------------------------------------------------------------");
 
        // verify each setter properly updates the field
        place.setZipcode("54321");
        place.setTown("Ankara");
        place.setState("ANK");
        System.out.println("Updated Place: " + place.toString());
        System.out.println("---------------------------------------------------------------------------");
 
        // ===== test the LocatedPlace class =====
        LocatedPlace locatedPlace = new LocatedPlace("12345", "Duzce", "DZC", 40.71, -74.0060);
        System.out.println("Initial LocatedPlace: " + locatedPlace.toString());
        System.out.println("---------------------------------------------------------------------------");
 
        // verify the coordinate getters
        System.out.println("Latitude: " + locatedPlace.getLatitude());
        System.out.println("Longitude: " + locatedPlace.getLongitude());
        System.out.println("---------------------------------------------------------------------------");
 
        // verify the coordinate setters
        locatedPlace.setLatitude(34.0522);
        locatedPlace.setLongitude(-118.2437);
        System.out.println("Updated LocatedPlace: " + locatedPlace.toString());
        System.out.println("---------------------------------------------------------------------------");
 
        // ===== test the PopulatedPlace class =====
        PopulatedPlace populatedPlace = new PopulatedPlace("12345", "Duzce", "DZC", 40.70, -74.60, 360000);
        System.out.println("Initial PopulatedPlace: " + populatedPlace.toString());
 
        // verify the population getter
        System.out.println("Population: " + populatedPlace.getPopulation());
        System.out.println("---------------------------------------------------------------------------");
 
        // verify the population setter
        populatedPlace.setPopulation(2000000);
        System.out.println("Updated PopulatedPlace: " + populatedPlace.toString());
        System.out.println("---------------------------------------------------------------------------");
 
        // launch the interactive console UI for testing the database operations
        // all getter and setter methods are exercised through MyPlaceDatabase's logic
        // so they get tested implicitly when using the menu options
        PDConsoleIO ui = new PDConsoleIO();
        PlaceDB pd = new PlaceDatabase();
        ui.processCommands(pd);
    }
}
