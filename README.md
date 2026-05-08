# Place Database

this is an oop assignment where i built a small database for storing geographical places. the idea was to practice inheritance by having three types of places: a basic place with just a zipcode and town name, a located place that also has coordinates, and a populated place that adds population data on top of that.

---

## classes

- **Place** - base class, stores zipcode, town and state
- **LocatedPlace** - extends Place, adds latitude and longitude
- **PopulatedPlace** - extends LocatedPlace, adds population count
- **PlaceDB** - interface that defines what a place database must be able to do
- **MyPlaceDatabase** - implements PlaceDB using an ArrayList
- **PDConsoleIO** - console UI for interacting with the database

---

## how to run

```bash
javac *.java
java PDConsoleIO
```

---

## what it does

when you run it, a menu appears with these options:

1. add a place (you choose how much data to provide - just zipcode, or coordinates too, or population as well)
2. look up a place by zipcode
3. list all places whose zipcode starts with a given prefix
4. calculate the distance between two zipcodes
5. exit

---

## what i learned

the main focus of this assignment was the inheritance chain. Place is the parent, LocatedPlace extends it, PopulatedPlace extends that. each subclass adds new fields and calls super() in its constructors to avoid rewriting the same initialization code.

the distance calculation uses the euclidean formula on the latitude and longitude values. i know this isnt accurate for real world distances since the earth is curved, but it works fine for this assignment.

one thing i had to be careful about in the distance method was using instanceof to check if both places actually have coordinates before trying to cast them to LocatedPlace. if you skip that check the program crashes with a ClassCastException.

---

## built with

- java
- netbeans

---

## author

Melih Kaan Metek  
Computer Engineering — Ankara Medipol University  
github: [melihkaanmetek](https://github.com/melihkaanmetek)
