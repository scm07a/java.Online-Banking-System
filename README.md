# Online Banking System

A console-based banking application built with **Java 25** and **Apache Maven**. Developed as an Object-Oriented Programming project to practise interface-based design, abstraction, inheritance, encapsulation, polymorphism, collections, and input validation.

> **Educational project only:** This application is a banking simulation. It does not connect to real financial institutions, and it is not intended for handling real money. Customer, account, and transaction data are held in memory and are lost when the application exits.

## Features

- Create customers with automatically assigned unique IDs.
- Create checking and savings accounts for each customer.
- Deposit and withdraw funds with account-specific limits.
- View all accounts belonging to a customer.
- View customer details, account count, and combined account balance.
- View the transaction history of an individual account.
- Edit customer names.
- Validate numeric input and handle invalid menu entries.
- Confirm before exiting the application.

## Account Rules

The application enforces the following example limits:

| Rule | Checking | Savings |
|---|---:|---:|
| Maximum account balance | 10,000,000 EGP | 1,000,000 EGP |
| Maximum deposit per transaction | 500,000 EGP | 100,000 EGP |
| Maximum withdrawal per transaction | 500,000 EGP | 100,000 EGP |
| Minimum deposit | 1 EGP | 1 EGP |
| Minimum withdrawal | 1 EGP | 1 EGP |
| Minimum balance after withdrawal | 0 EGP | 500 EGP |

New accounts start with a balance of 0 EGP. A savings account can receive deposits from that starting balance, but a withdrawal is only allowed when at least 500 EGP remains afterward.

These limits are project-defined rules and do not represent real banking policies.

## Requirements

- **JDK 25**
- **Apache Maven**

The application uses Java 25's compact source-file feature for its entry point. Make sure Maven is using JDK 25 when building the project.

Check your installed versions:

```bash
java -version
mvn -version
```

## Build and Run

Clone the repository:

```bash
git clone https://github.com/scm07a/java.Online-Banking-System.git
cd java.Online-Banking-System
```

Build the project:

```bash
mvn clean package
```

Run the generated JAR:

```bash
java -jar target/online-banking-system-1.0-SNAPSHOT.jar
```

## Main Menu

| Option | Operation |
|---:|---|
| 1 | Create a new customer |
| 2 | Create a checking or savings account |
| 3 | Deposit funds |
| 4 | Withdraw funds |
| 5 | View a customer's accounts |
| 6 | View customer information |
| 7 | View an account's transaction history |
| 8 | Edit a customer's name |
| 0 | Exit the application |

## Project Structure

```text
src/
└── main/
    ├── java/
    │   ├── Main.java
    │   ├── BankingService.java
    │   ├── Customer.java
    │   ├── accounts/
    │   │   ├── Account.java
    │   │   ├── AbstractAccount.java
    │   │   ├── CheckingAccount.java
    │   │   ├── SavingsAccount.java
    │   │   └── Transaction.java
    │   └── utils/
    │       └── ConsoleUtils.java
    └── resources/
        └── save.data
pom.xml
```

## OOP Design

The account model separates the public contract from the shared implementation:

- **`Account`** — an interface defining the operations and information exposed by every account, including deposits, withdrawals, balance, ID, and transaction history.
- **`AbstractAccount`** — a package-private abstract base class that provides shared account state and functionality, including the balance, unique account ID, and transaction collection.
- **`CheckingAccount`** — extends `AbstractAccount` and implements `Account`, applying checking-account limits.
- **`SavingsAccount`** — extends `AbstractAccount` and implements `Account`, applying savings-account limits.
- **`Customer`** — stores a customer's accounts and provides customer information, account lookup, and total-balance calculations.
- **`Transaction`** — represents a successful deposit or withdrawal, recording its ID, account ID, type, amount, and resulting balance.
- **`BankingService`** — coordinates customer creation, account operations, lookups, and transaction-history display.
- **`ConsoleUtils`** — contains reusable console helpers.

The use of the `Account` interface allows the customer and banking-service code to work with accounts through a common type, while each concrete account applies its own rules.

## Current Limitations

- Data is stored in memory; there is currently no implemented file or database persistence.
- The application is a command-line program; it does not include a graphical interface.
- Monetary values currently use Java `double`, which is not ideal for exact financial calculations.
- This project is intended for OOP practice and demonstration, not production banking use.
