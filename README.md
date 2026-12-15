# Online Banking System

A console-based banking application built with Java 25 and Apache Maven. This project was developed as an object-oriented programming project to practise classes, inheritance, abstraction, encapsulation, polymorphism, collections, and input validation.

> **Note:** This is an educational simulation. It does not connect to real banking services, and customer/account data is stored in memory only. Data is reset when the application exits.

## Features

- Create customers and assign each customer a unique ID.
- Open checking and savings accounts for customers.
- Deposit and withdraw money subject to account-specific limits.
- View a customer's accounts and account details.
- View customer information, including account count and total balance.
- View recorded transaction history.
- Edit a customer's name.
- Validate menu choices and handle invalid numeric input.

## Account Rules

The application uses the following limits:

| Rule | Checking Account | Savings Account |
|---|---:|---:|
| Maximum account balance | 10,000,000 EGP | 1,000,000 EGP |
| Maximum deposit per transaction | 500,000 EGP | 100,000 EGP |
| Maximum withdrawal per transaction | 500,000 EGP | 100,000 EGP |
| Minimum deposit | 1 EGP | 1 EGP |
| Minimum withdrawal | 1 EGP | 1 EGP |
| Minimum remaining balance | 0 EGP | 500 EGP |

These are example rules defined for this project, not actual banking policies.

## Requirements

- **JDK 25**
- **Apache Maven 3.10.3 or newer**

The project uses Java 25's compact source-file feature for its entry point, so it must be built and run with JDK 25.

## Build and Run

Clone the repository and open a terminal in the project directory.

Build the application:

```bash
mvn clean package
```

Run the generated JAR:

```bash
java -jar target/online-banking-system-1.0-SNAPSHOT.jar
```

## Main Menu

Once the application starts, use the numbered menu to access its features:

| Option | Action |
|---:|---|
| 1 | Create a new customer |
| 2 | Create a bank account |
| 3 | Deposit |
| 4 | Withdraw |
| 5 | View accounts |
| 6 | View customer information |
| 7 | View transaction history |
| 8 | Edit customer name |
| 0 | Exit |

## Project Structure

```text
src/
└── main/
    └── java/
        ├── Main.java
        ├── BankingService.java
        ├── Customer.java
        ├── accounts/
        │   ├── Account.java
        │   ├── CheckingAccount.java
        │   ├── SavingsAccount.java
        │   └── Transaction.java
        └── utils/
            └── ConsoleUtils.java
pom.xml
```

### OOP Design

- **Account** is an abstract base class that defines the common account structure and deposit/withdraw operations.
- **CheckingAccount** and **SavingsAccount** extend `Account` and implement their own transaction constraints.
- **Customer** manages a customer's accounts and provides customer-related information.
- **Transaction** represents a recorded account transaction.
- **BankingService** handles customer and account operations.
- **ConsoleUtils** contains reusable console utilities.

## Limitations

- Data is not persisted; all customers, accounts, and transactions exist only while the application is running.
- This project is intended for learning and demonstration, not real-world financial use.
