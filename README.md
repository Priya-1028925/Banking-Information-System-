# Banking Information System - Core Java Prototype

A comprehensive Banking Information System prototype developed in Core Java, demonstrating key functionalities of a real banking system.

## Features

### Account Management
- Create new bank accounts (Savings, Checking, Business)
- Account activation and deactivation
- Multi-account support per customer
- Account balance inquiry
- Account details view

### Transaction Management
- Deposit money into accounts
- Withdraw money from accounts
- Transfer money between accounts
- Transaction history with detailed logs
- Real-time transaction status tracking

### Banking Operations
- Interest calculation for Savings accounts (2% annual)
- Monthly statement generation
- Transaction fees for Checking accounts
- Account overdraft protection (up to -$500)
- Minimum balance enforcement
- Monthly maintenance fees for Business accounts

### User Management
- Customer registration and login
- Role-based access (Customer, Admin)
- Secure password storage
- Account linking to customers

### Admin Features
- View all customers
- View all accounts
- Generate system reports
- Monitor transactions
- View account statistics

## Project Structure

```
Banking-System/
├── src/
│   ├── com/banking/
│   │   ├── model/
│   │   │   ├── Customer.java
│   │   │   ├── Account.java
│   │   │   ├── SavingsAccount.java
│   │   │   ├── CheckingAccount.java
│   │   │   ├── BusinessAccount.java
│   │   │   ├── Transaction.java
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   └── CustomerRepository.java
│   │   ├── service/
│   │   │   ├── AccountService.java
│   │   │   ├── TransactionService.java
│   │   │   └── AuthenticationService.java
│   │   ├── ui/
│   │   │   └── BankingSystemUI.java
│   │   └── BankingApplication.java
├── README.md
└── .gitignore
```

## System Requirements

- Java 8 or higher
- No external dependencies (Core Java only)

## How to Run

### 1. Compile the project:
```bash
javac -d bin src/com/banking/**/*.java
```

### 2. Run the application:
```bash
java -cp bin com.banking.BankingApplication
```

## Usage Example

### Customer Operations
1. Register as a new customer
2. Create a Savings, Checking, or Business Account
3. Deposit money
4. Withdraw money
5. Transfer to another account
6. View transaction history
7. View balance and account details

### Admin Operations
1. Login as admin
2. View all customers
3. View all accounts
4. View all transactions
5. Generate system reports

## Account Types

### Savings Account
- **Interest Rate**: 2% per annum
- **Minimum Balance**: $100
- **Interest Credited**: Monthly
- **Overdraft**: Not allowed
- **Daily Limit**: $10,000

### Checking Account
- **Interest Rate**: None
- **Minimum Balance**: $0
- **Transaction Fee**: $1 per transaction
- **Overdraft Protection**: Up to -$500
- **Daily Limit**: $20,000

### Business Account
- **Interest Rate**: None
- **Minimum Balance**: $1,000
- **Monthly Maintenance**: $25
- **Daily Limit**: $50,000
- **Transaction Limit**: Unlimited

## Key Classes

### Model Classes
- **Customer**: Represents a bank customer with personal details
- **Account**: Abstract base class for all account types
- **SavingsAccount**: Account with interest earning capabilities
- **CheckingAccount**: Account with overdraft protection
- **BusinessAccount**: High-limit account for businesses
- **Transaction**: Records all banking transactions
- **User**: Authentication and role management

### Repository
- **CustomerRepository**: Singleton pattern for customer data management

### Services
- **AccountService**: Manage account operations
- **TransactionService**: Handle transactions
- **AuthenticationService**: User authentication and authorization

## Design Patterns Used

1. **Singleton Pattern**: Repository and Service classes
2. **Strategy Pattern**: Different account types with different behaviors
3. **MVC Pattern**: Separation of UI, Service, and Data layers
4. **Factory Pattern**: Account creation
5. **Encapsulation**: Data hiding and protection

## Security Features

- User login authentication
- Password encryption (MD5 hash for demo)
- Role-based access control
- Transaction limits based on account type
- Account status validation
- Overdraft protection limits

## Default Credentials

### Admin
- Username: `admin`
- Password: `admin123`

### Sample Customer 1
- Username: `john`
- Password: `john123`

### Sample Customer 2
- Username: `jane`
- Password: `jane123`

## Future Enhancements

- Database integration (MySQL/PostgreSQL)
- GUI using Swing/JavaFX
- REST API using Spring Boot
- Bill payments functionality
- Loan management system
- Credit card integration
- Mobile app companion
- Email notifications
- Transaction scheduling
- Account reconciliation

## Version

Version 1.0.0 - Initial Prototype (May 2026)

## Author

Created as a Banking System Learning Project

## License

Open source for educational purposes
