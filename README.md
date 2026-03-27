# Loan Management System

A **Java console-based Loan Management System** built using **Object-Oriented Programming (OOP)** principles.  
This project simulates how a loan platform works by allowing customers to apply for loans, admins to review and approve/reject applications, and users to track loan and payment details.

---

## 📌 Project Overview

The **Loan Management System** is designed to manage the basic workflow of loan processing in a financial environment.

It includes functionalities such as:

- Customer registration and profile management
- Loan application submission
- Loan approval / rejection by admin
- Loan repayment tracking
- Role-based user handling
- Console-based interaction

This project is mainly built for **learning Low-Level Design (LLD)** and applying **Java OOP concepts** in a real-world style project.

---

## 🚀 Features

### 👤 Customer Module
- Create customer account
- View profile details
- Apply for a loan
- Check loan status
- Repay loan / track payments

### 🛠️ Admin Module
- Create admin account
- View customer loan requests
- Approve or reject loans
- Manage loan records
- Admin id "A101" , Password "admin@123"

### 💳 Loan Module
- Create loan applications
- Store loan type, amount, duration, and status
- Track loan approval flow

### 💰 Payment Module
- Handle repayment logic
- Maintain payment details
- Track repayment status

---

## 🧱 OOP Concepts Used

This project is built using the following **Object-Oriented Programming principles**:

- **Abstraction** → Common behaviors modeled through abstract classes/interfaces
- **Encapsulation** → Private fields with getters/setters
- **Inheritance** → Classes like `Customer` and `Admin` extending a base `User`
- **Polymorphism** → Method overriding and flexible object handling

---

## 🛠️ Technologies Used

- **Java**
- **OOP**
- **Collections Framework**
- **Exception Handling**
- **Console-based UI**

---

## 📂 Project Structure

```text
Loan_Management_System/
│
├── Main.java
├── User.java
├── Customer.java
├── Admin.java
├── Loan.java
├── Payment.java
├── LoanManager.java
├── Role.java
└── .gitignore
