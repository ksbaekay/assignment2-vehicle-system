# Vehicle Management System

## A. Project Overview
This project is a Vehicle Management System written in Java for OOP Assignment 2. It stores different types of vehicles (car, motorcycle, truck) and their drivers.

- **Inheritance:** Car, Motorcycle and Truck extend the abstract class Vehicle.
- **Abstraction:** Vehicle is abstract and declares startEngine() and stopEngine() without a body.
- **Composition and aggregation:** each Vehicle has a Driver field. One Driver can be assigned to many vehicles.

## B. Class Hierarchy
- Vehicle (abstract): fields brand and year, abstract methods startEngine() and stopEngine(), concrete method displayInfo().
- Car: adds doors and fuelType.
- Motorcycle: adds hasSidecar.
- Truck: adds capacity and numAxles.
- Driver: fields name and licenseNumber, method displayDriverInfo().

**Overridden methods:** every subclass overrides startEngine() and stopEngine() with its own message.

**Access modifiers:**
- protected for brand and year in Vehicle, so subclasses can use them.
- private for the fields of subclasses and for driver in Vehicle.
- default (no modifier) for hasLicense() in Driver, visible only inside the package.

## C. Instructions to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance simplified the design a lot. I wrote brand, year and displayInfo() once in the abstract class Vehicle, and Car, Motorcycle and Truck got them automatically. Method overriding let each subclass have its own startEngine() and stopEngine(), while in Main I can keep all vehicles in one Vehicle array and call the same methods in a loop without any if statements. The hardest part was the access modifiers. I had to understand why brand and year are protected while other fields are private, and that a method without a modifier is visible only inside its package. Constructor chaining was also tricky, because super(brand, year) must be the first line of a subclass constructor.