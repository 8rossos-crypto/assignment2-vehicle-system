# Vehicle Management System

## Project Overview

This project is a simple vehicle management system written in Java.
It manages different types of vehicles and their drivers.

## Class Structure

- Vehicle — abstract parent class.
- Car — subclass with doors and fuel type.
- Motorcycle — subclass with sidecar information.
- Truck — subclass with capacity and number of axles.
- Driver — stores driver information.
- Main — creates objects and runs the program.

## OOP Principles

- Inheritance — Car, Motorcycle and Truck inherit from Vehicle.
- Abstraction — Vehicle contains abstract methods.
- Polymorphism — different vehicle objects are stored in one Vehicle array.
- Aggregation — one driver can be assigned to multiple vehicles.

## Access Modifiers

- private — access inside the same class.
- protected — access inside the same package and in subclasses.

## How to Run

```bash
cd src
javac *.java
java Main
```

## Screenshot

![Program Output](docs/output2.png)

## Reflection

I learned how to use inheritance, abstract classes and polymorphism.

Inheritance helped me reuse code from the parent class.
Abstract classes helped me create a general structure for vehicles.
Polymorphism helped me work with different classes(vechicles) using one array.