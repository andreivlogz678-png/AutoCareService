# AutoCare Service - Java OOP Project

AutoCare Service is a small Java console application that models a simplified car service booking platform. The project was designed as a beginner-friendly portfolio project for demonstrating the fundamental concepts of Object-Oriented Programming in Java.

The business idea is similar in complexity to a basic food delivery platform, but the domain is different: instead of restaurants, menus, products and orders, the application contains service centers, service menus, vehicle maintenance tasks and appointments.

## Project scenario

A customer owns one or more vehicles and wants to book a maintenance appointment at a car service center. The service center has a list of available services, such as oil change, inspection and brake replacement. Each service can require parts, has a labor price and an estimated duration. A mechanic is assigned to the appointment, and the customer can pay using different payment methods.

## Main OOP concepts used

### 1. Classes and objects

The project defines multiple real-world entities as Java classes:

- `User`
- `Customer`
- `Mechanic`
- `Vehicle`
- `Address`
- `ServiceCenter`
- `ServiceMenu`
- `ServiceTask`
- `ServicePart`
- `Appointment`
- `Payment`

Each class is instantiated in `App.java` to simulate a complete service appointment flow.

### 2. Encapsulation

Most fields are private and accessed through getters and setters. For example, `Customer`, `Vehicle`, `ServiceTask` and `Payment` protect their internal state and expose controlled access methods.

### 3. Inheritance

`Customer` and `Mechanic` both extend the base class `User`.

```java
public class Customer extends User
public class Mechanic extends User
```

This avoids duplicate fields such as `name`, `phone`, `username`, `password` and `email`.

### 4. Polymorphism through method overriding

The base class `User` defines methods such as `display()` and `identify()`. The child classes override these methods to provide behavior specific to customers and mechanics.

```java
@Override
public void identify() {
    System.out.println("I am a customer who books car service appointments.");
}
```

### 5. Polymorphism through interfaces

The project defines a `PaymentMethod` interface:

```java
public interface PaymentMethod {
    boolean pay(Customer customer, double amount);
}
```

The interface is implemented by multiple payment strategies:

- `WalletPayment`
- `LoyaltyPointsPayment`
- `CardPayment`

This allows an appointment payment to use different payment methods without changing the `Appointment` class.

### 6. Composition and aggregation

Several classes are built from other classes:

- A `Customer` has an `Address` and a list of `Vehicle` objects.
- A `ServiceCenter` has an `Address`, a `ServiceMenu` and a list of `Mechanic` objects.
- A `ServiceTask` contains a list of `ServicePart` objects.
- An `Appointment` contains a `Customer`, a `Vehicle`, a `ServiceCenter`, a `Mechanic` and selected services.

### 7. Collections

The project uses Java collections such as:

- `ArrayList` for lists of vehicles, services, mechanics and parts
- `HashSet` / `Set` to collect all unique parts required for an appointment

### 8. Constructors and constructor overloading

`ServicePart` includes overloaded constructors. If the caller does not specify whether a part is original/OEM, the default is `true`.

```java
public ServicePart(String name, double price) {
    this(name, price, true);
}
```

### 9. Method overloading

`App.java` contains overloaded `add` methods to demonstrate compile-time polymorphism:

```java
add(int a, int b)
add(String firstName, String lastName)
add(int[] numbers)
```

### 10. `toString`, `equals` and `hashCode`

The main domain classes override these methods to demonstrate object comparison, readable display and correct behavior inside hash-based collections.

## Folder structure

```text
AutoCareService/
├── README.md
└── src/
    ├── Address.java
    ├── App.java
    ├── Appointment.java
    ├── AppointmentStatus.java
    ├── CardPayment.java
    ├── Customer.java
    ├── LoyaltyPointsPayment.java
    ├── Mechanic.java
    ├── Payment.java
    ├── PaymentMethod.java
    ├── ServiceCenter.java
    ├── ServiceMenu.java
    ├── ServicePart.java
    ├── ServiceTask.java
    ├── TimeInterval.java
    ├── User.java
    ├── Vehicle.java
    └── WalletPayment.java
```

## How to run

From the project root:

```bash
cd AutoCareService
javac -d bin src/*.java
java -cp bin App
```

The application will print a complete simulation:

1. Customer and vehicle creation
2. Service center and service menu creation
3. Mechanic assignment
4. Appointment creation and confirmation
5. Required parts extraction
6. Payment processing
7. Final appointment summary

## Why this project is good for a GitHub portfolio

This project is useful for a beginner Java portfolio because it demonstrates the core OOP concepts in a clear, realistic domain without being too large or too abstract. It also shows that the student can transfer the same programming ideas to a different business problem, rather than simply rewriting the same food delivery application in another language.

## Possible future improvements

- Add user input through the console
- Add appointment cancellation and rescheduling
- Add file persistence for customers and appointments
- Add unit tests
- Add package structure
- Add a simple GUI
- Add service availability validation based on mechanic schedule
