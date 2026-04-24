# Banking System GUI

A simple Java-based Banking System application with a Graphical User Interface (GUI) built using Swing and AWT. The application allows users to open an account, perform transactions like deposits and withdrawals, check their balance, and save their account details to a MySQL database.

## Features

- **Open Account:** Create a new bank account by providing Customer Name, Account Number, and Initial Deposit.
- **Deposit:** Add funds to the account balance.
- **Withdraw:** Withdraw funds from the account (includes a daily limit check of ₹1000 and insufficient balance validation).
- **Check Balance:** View the current account balance.
- **Save to Database:** Account details are saved to a MySQL database upon logout.

## Technologies Used

- **Java:** Core logic and application structure.
- **Java Swing & AWT:** Graphical User Interface.
- **JDBC (Java Database Connectivity):** To connect and interact with the MySQL database.
- **MySQL:** Relational database for storing account details.

## Prerequisites

To run this application, you need to have the following installed on your system:

- Java Development Kit (JDK) 8 or higher.
- MySQL Server.
- MySQL Connector/J (JDBC driver for MySQL) - provided in the `mysql-connector-j-9.7.0` folder.

## Database Setup

1. Start your MySQL Server.
2. Create a new database named `bankdb`:
   ```sql
   CREATE DATABASE bankdb;
   ```
3. Use the newly created database:
   ```sql
   USE bankdb;
   ```
4. Create the `accounts` table:
   ```sql
   CREATE TABLE accounts (
       account_number INT PRIMARY KEY,
       name VARCHAR(255) NOT NULL,
       balance DOUBLE NOT NULL
   );
   ```
5. Ensure your MySQL credentials match the ones in `DBconnection.java`. By default, it expects:
   - **Host:** `localhost:3306`
   - **Database:** `bankdb`
   - **Username:** `root`
   - **Password:** `root`

   *(If your MySQL credentials are different, update them in the `DBconnection.java` file).*

## How to Run

1. Clone or download the repository to your local machine.
2. Open a terminal or command prompt and navigate to the project directory.
3. Compile the Java files. Make sure to include the MySQL Connector JAR in your classpath:
   ```sh
   javac -cp ".;mysql-connector-j-9.7.0/mysql-connector-j-9.7.0.jar" *.java
   ```
   *(On Unix/Linux/macOS, use `:` instead of `;` as the classpath separator).*
4. Run the application:
   ```sh
   java -cp ".;mysql-connector-j-9.7.0/mysql-connector-j-9.7.0.jar" BankingSystemGUI
   ```

## Application Flow

1. **Menu Screen:** The application starts on the welcome screen where you can enter the Customer Name, Account Number, and Initial Deposit to open a new account.
2. **Dashboard Screen:** After opening an account, you are directed to the dashboard where you can Deposit, Withdraw, check Balance, or Logout.
3. **Logout:** Clicking Logout will save your current account data to the MySQL database and return you to the Menu screen.
