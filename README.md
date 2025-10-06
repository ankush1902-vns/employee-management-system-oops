Payroll Management System (Java OOP Project)
📌 Overview

This project is a Payroll Management System built in Java, demonstrating key Object-Oriented Programming (OOP) principles such as abstraction, inheritance, and polymorphism.
It allows adding, removing, and displaying different types of employees — both full-time and part-time — with automatic salary calculation.

⚙️ Features

🧍‍♂️ Employee Management — Add or remove employees dynamically.

💼 Multiple Employee Types — Supports Full-Time and Part-Time employees.

💰 Automatic Salary Calculation — Calculates salary based on employee type.

🧩 Abstraction & Polymorphism — Uses abstract classes and method overriding.

🧾 Clean Output — Displays employee details with salary computation.

main1.java
├── employee (Abstract Class)
│   ├── getName()
│   ├── getId()
│   ├── calculateSalary() [abstract]
│
├── FulltimeEmployee (Subclass)
│   └── Overrides calculateSalary()
│
├── parttimeEmployee (Subclass)
│   └── Overrides calculateSalary()
│
├── payroll (Class)
│   ├── addEmployee()
│   ├── deleteEmployee()
│   └── display()
│
└── main1 (Main Class)
    └── main() — Runs the program
Abstraction — Base class employee defines abstract behavior for salary calculation.

Inheritance — Derived classes (FulltimeEmployee, parttimeEmployee) extend employee.

Polymorphism — Dynamic method binding for calculateSalary().

Encapsulation — Data fields are private with public getters.

Language: Java

Paradigm: Object-Oriented Programming (OOP)

Tools: VS Code / IntelliJ / Command Line
