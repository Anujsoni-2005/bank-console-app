# Bank Console App

A console-based banking application built with **Core Java** (no external frameworks or databases) as a hands-on practice project for object-oriented design, layered architecture, and Java standard library fundamentals.

## Core Java Concepts Practiced

- **Object-Oriented Programming (OOP):** Encapsulation, interfaces (`BankService`), and implementations (`BankServicempl`)
- **Layered Architecture:** Separation of concerns across `app`, `service`, `repository`, and `domain` packages
- **Collections Framework:** In-memory storage and lookups using `HashMap`, `ArrayList`, and `List`
- **Modern Java Syntax:** Text blocks (`"""`) and arrow switch expressions (`->`)
- **Streams & Lambdas:** Sorting accounts and transaction statements with `Stream`, `Comparator`, and `Collectors`
- **Null Safety & Utilities:** `Optional` in repository lookups, `UUID` for IDs, and `java.time.LocalDateTime` for transaction timestamps
- **Enums:** Strongly typed transaction categories (`DEPOSIT`, `WITHDRAW`, `TRANSFER_IN`, `TRANSFER_OUT`)

## Project Structure

```text
src/
├── app/
│   └── Main.java                    # CLI menu loop and user input handling
├── domain/
│   ├── Account.java                 # Bank account model (accountNumber, customerId, type, balance)
│   ├── Customer.java                # Customer model (id, name, email)
│   ├── Transaction.java             # Transaction record (id, accountNumber, type, amount, note, timestamp)
│   └── Type.java                    # Enum for transaction types
├── repository/
│   ├── AccountRepository.java       # In-memory account store (Map<String, Account>)
│   └── TransactionRepository.java   # In-memory transaction ledger (Map<String, List<Transaction>>)
└── service/
    ├── BankService.java             # Banking operations contract
    └── impl/
        └── BankServicempl.java      # Business logic, balance checks, and transaction logging
```

## Features

1. **New Account** — Creates an account with an auto-generated account number (`AC000001`, `AC000002`, ...) and an optional initial deposit.
2. **Deposit** — Credits an account and records a `DEPOSIT` transaction.
3. **Withdraw** — Debits an account with insufficient-balance validation and records a `WITHDRAW` transaction.
4. **Transfer** — Moves funds between two distinct accounts and logs paired `TRANSFER_OUT` / `TRANSFER_IN` transactions.
5. **Account Statement** — Displays all transactions for an account sorted chronologically by timestamp.
6. **List Accounts** — Lists all registered accounts sorted by account number.
7. **Search Accounts by Customer Name** — *(Planned / WIP)* Menu option reserved for future implementation.

## Getting Started

### Prerequisites

- **JDK 22** (or newer; uses text blocks and switch expressions)

### Compile & Run

From the project root:

```bash
javac -d out src/domain/*.java src/repository/*.java src/service/*.java src/service/impl/*.java src/app/Main.java
java -cp out app.Main
```

Or open the folder directly in **IntelliJ IDEA** and run `src/app/Main.java`.

## Ideas for Further Practice

- Implement **Search Accounts by Customer Name** using `Customer` and a `CustomerRepository`
- Replace generic `RuntimeException` errors with custom checked/unchecked exceptions (e.g., `AccountNotFoundException`, `InsufficientBalanceException`)
- Add input validation for negative amounts, invalid numbers, and unknown menu choices
- Persist accounts and transactions to CSV/JSON files or a SQL database via JDBC
- Add JUnit unit tests for `BankServicempl`
