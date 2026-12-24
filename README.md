# Bank Management System

A simple Bank Management System built with Java, JDBC, MySQL, HTML, CSS, and JavaScript.

## Technology Stack

- **Java** - Backend logic
- **JDBC** - Database connectivity
- **MySQL** - Database
- **HTML** - Frontend structure
- **CSS** - Styling
- **JavaScript** - Frontend interactivity

## Project Structure

```
Bank/
├── src/
│   ├── model/          # Data models
│   │   ├── User.java
│   │   ├── Customer.java
│   │   ├── Employee.java
│   │   ├── Account.java
│   │   └── Transaction.java
│   ├── dao/            # Data Access Objects
│   │   ├── UserDAO.java
│   │   ├── CustomerDAO.java
│   │   ├── EmployeeDAO.java
│   │   ├── AccountDAO.java
│   │   └── TransactionDAO.java
│   ├── service/        # Business logic
│   │   ├── CustomerService.java
│   │   ├── EmployeeService.java
│   │   └── AccountService.java
│   ├── util/           # Utilities
│   │   └── DBConnection.java
│   └── Main.java       # Entry point
├── web/                # Frontend files
│   ├── index.html
│   ├── customer-*.html
│   ├── employee-*.html
│   ├── admin-*.html
│   ├── styles.css
│   └── *.js
└── schema.sql          # Database schema
```

## Setup Instructions

### 1. Database Setup

1. Install MySQL if not already installed
2. Create the database:

```sql
CREATE DATABASE bankdb;
USE bankdb;
```

3. Run the schema.sql file to create tables:

```bash
mysql -u root -p bankdb < schema.sql
```

Or execute the SQL commands in schema.sql manually in your MySQL client.

### 2. Configure Database Connection

Edit `src/util/DBConnection.java` and update the database credentials:

```java
private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
private static final String USERNAME = "root";  // Your MySQL username
private static final String PASSWORD = "";      // Your MySQL password
```

### 3. Add MySQL JDBC Driver

Download the MySQL JDBC Connector/J driver and add it to your project's classpath:
- Download from: https://dev.mysql.com/downloads/connector/j/
- Add the JAR file to your project's lib directory or build path

### 4. Compile and Run

Compile the Java files:

```bash
javac -d bin -cp .:mysql-connector-j-8.x.x.jar src/*.java src/model/*.java src/dao/*.java src/service/*.java src/util/*.java
```

Run the application:

```bash
java -cp bin:mysql-connector-j-8.x.x.jar Main
```

## Default Admin Account

- **Username:** admin
- **Password:** admin123

⚠️ **Important:** Change the default admin password in production!

## Features

### Customer Features
- Registration with validation
- Login
- Dashboard with account information
- Deposit money
- Withdraw money
- Transfer money to other accounts
- View transaction history
- Edit profile

### Employee Features
- Registration
- Login
- Dashboard
- Search customers
- Freeze customer accounts
- Unfreeze customer accounts
- Block customer accounts

### Admin Features
- Login (no registration)
- Dashboard with tabbed interface
- View all customers
- Delete customers
- View all employees
- Delete employees
- View all transactions

## Database Schema

### Tables

- **users** - User authentication information
- **customers** - Customer personal information
- **employees** - Employee personal information
- **accounts** - Bank account information
- **transactions** - Transaction records

## Notes

- This is a simple demonstration project intended for educational purposes
- The frontend uses localStorage for demo purposes
- For production use, implement proper authentication, security, and error handling
- The current implementation serves HTML files locally; for full functionality, implement a proper web server or REST API

## Security Considerations

⚠️ **This is a demonstration project and lacks proper security measures:**

- Passwords are stored in plain text (should use hashing)
- No session management
- No input sanitization against SQL injection (though PreparedStatement is used)
- No CSRF protection
- No rate limiting
- Default admin credentials should be changed

## Future Enhancements

- Implement proper password hashing (BCrypt, Argon2)
- Add session management and JWT tokens
- Implement proper REST API
- Add email verification
- Implement OTP for transactions
- Add audit logging
- Implement proper error handling and validation
- Add unit and integration tests
