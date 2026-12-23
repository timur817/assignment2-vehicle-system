# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a Java console application built to demonstrate core Object-Oriented Programming (OOP) principles: abstraction, inheritance, method overriding, composition, and aggregation. The system models different types of vehicles (`Car`, `Motorcycle`, `Truck`) and assigns `Driver` objects to them.

- **Abstraction:** `Vehicle` is an abstract superclass that defines a common template with abstract methods (`startEngine()`, `stopEngine()`).
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse its shared fields and methods.
- **Composition & Aggregation:** Each `Vehicle` holds a reference to a `Driver` object, and one `Driver` can be assigned to multiple vehicles independently.

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass):**
  - Fields: `protected String brand`, `protected int year`, `protected Driver driver`.
  - Methods: concrete `displayInfo()`, `displayDriver()`, `setDriver()`, `getDriver()`, and abstract `startEngine()`, `stopEngine()`.
- **`Car` (Subclass of `Vehicle`):** Adds `doors` (`int`) and `fuelType` (`String`). Calls `super(brand, year)` in the constructor and overrides `startEngine()` and `stopEngine()` for car-specific output.
- **`Motorcycle` (Subclass of `Vehicle`):** Adds `hasSidecar` (`boolean`). Calls `super(brand, year)` and overrides `startEngine()` and `stopEngine()`.
- **`Truck` (Subclass of `Vehicle`):** Adds `capacity` (`double`) and `numAxles` (`int`). Calls `super(brand, year)` and overrides `startEngine()` and `stopEngine()`.
- **`Driver`:** Stores `name` and `licenseNumber` with a `displayDriverInfo()` method.

**Access Modifiers Used:**
- `protected` is used for `brand`, `year`, and `driver` in `Vehicle` so subclasses can access them directly while keeping them hidden from unrelated classes in other packages.
- `private` is used for subclass-specific fields (and `Driver` fields) to enforce encapsulation.
- `public` is used for constructors and methods that need to be called from `Main`.

## C. Instructions to Compile and Run
1. Clone the repository: `git clone https://github.com/timur817/assignment2-vehicle-system.git`
2. Go to the project folder: `cd assignment2-vehicle-system`
3. Compile the source files: `javac -d out src/*.java`
4. Run the program: `java -cp out Main`ss

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Using inheritance simplified the design because common fields (`brand`, `year`, `driver`) and shared methods (`displayInfo()`, `displayDriver()`) were written once in the abstract `Vehicle` class instead of being duplicated across `Car`, `Motorcycle`, and `Truck`. Method overriding then allowed each subclass to customize `startEngine()` and `stopEngine()` with its own behavior, while a single `Vehicle[]` loop in `Main` called the right implementation for each object automatically.

Working with `protected` and default (package-private) access modifiers also required paying attention to visibility rules. In this project all classes are in the default package, so default access already lets them see each other's fields, whereas `protected` makes it clearer that those fields are specifically intended for subclasses. Another small detail was checking `driver != null` in `displayDriver()` to avoid a `NullPointerException` if a vehicle does not have a driver assigned yet.