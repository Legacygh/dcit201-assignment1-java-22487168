# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

- **Full Name:kyei jonathan kwabena
- **Student ID: 22487168
- **Repository Link:** https://github.com/legacygh/dcit201-assignment1-java-22487168

## Repository Structure

```text
dcit201-assignment1-java-<studentID>/
├── .gitignore
├── README.md
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

## How to Run Each Question

Run each command from the repository root (or `cd` into each folder directly):

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Program Outputs

### Question 1 Output (`WalletTest`)
```text
(Paste your terminal output from java WalletTest here)
```

### Question 2 Output (`VehicleTest`)
```text
(Paste your terminal output from java VehicleTest here)
```

### Question 3 Output (`PayrollTest`)
```text
(Paste your terminal output from java PayrollTest here)
```

### Question 4 Output (`NotificationTest`)
```text
(Paste your terminal output from java NotificationTest here)
```

## Answers to "In your README" Questions

### Question 1: Encapsulation
There is no `setBalance()` method because the balance should only change through controlled operations (`deposit`, `withdraw`, and `transfer`) that validate the rules—rejecting non-positive amounts, checking the PIN, verifying sufficient funds, enforcing the daily limit, and incrementing `transactionCount`. There is no `getPin()` method because a PIN is sensitive security data and should never be exposed outside the class; verification happens internally. If `balance` were `public`, external code could set negative balances, credit money without a deposit, or bypass `DAILY_LIMIT` and transaction tracking.

### Question 2: Inheritance

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Trying to override `getRegistrationNumber()` in `Taxi` fails to compile:

```text
Taxi.java: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

This happens because `Vehicle.getRegistrationNumber()` is marked `final`, preventing subclasses from changing how registration numbers are returned.

### Question 3: Polymorphism
- **Compile-time polymorphism (method overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` share the same name with different parameter lists, resolved at compile time.
- **Run-time polymorphism (method overriding):** Looping over `Employee[]` and calling `toString()`, `calculatePay()`, and `getRole()` dispatches to the actual object's class at run time (`Employee`, `HourlyEmployee`, `CommissionEmployee`, or `Intern`), so each staff member reports its own role and pay.

### Question 4: Abstraction

Trying `new Notification(...)` in `main` fails to compile:

```text
NotificationTest.java: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` cannot be instantiated directly because it is an `abstract` class with unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`). `Notification` is an abstract class because all channels share state (`recipient`, `message`) and common behavior (`getRecipient()`, `getMessage()`, and `final send()`), whereas `Schedulable` is an interface because scheduling is an optional capability implemented by `SmsNotification` and `EmailNotification`, not `PushNotification`.

## AI Tool Usage Statement

Used an AI assistant to clarify requirements, draft starter classes/tests, and review edge cases. All files were placed in their folders, compiled, tested locally, and reviewed so every line can be explained during the lab demo.