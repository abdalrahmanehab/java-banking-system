# Java Core Banking Engine

A robust backend banking system built with Java, demonstrating core Object-Oriented Programming principles.

## Features
* **Inheritance & Polymorphism:** Dynamic interest calculations across diverse account types (Savings, Checking, Loan, Fixed Deposit).
* **Interface Design:** Implementation of `Taxable` and `Transferable` contracts for specific account behaviors.
* **Custom Error Handling:** Built-in `InsufficientFundsException` to safely block invalid transactions.
* **Automated Monthly Processing:** A central `Bank` engine that syncs customer accounts, processes monthly interest, and collects taxes.

## How to Run
1. Compile the Java files.
2. Run `Main.java` to see a live simulation of transactions, exception handling, and monthly processing.