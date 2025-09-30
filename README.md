# JDBC (Java Database Connectivity) Notes

## 1. J2EE Overview

J2EE (Java 2 Platform, Enterprise Edition) is used for developing dynamic web applications. It combines several technologies.

* **Frontend**: HTML, CSS, JavaScript (Bootstrap or Tailwind CSS)
* **Backend**: Core Java
* **Database**: MySQL
* **Connectivity**: JDBC is used to connect the backend (Java application) with the database.

### Core Java vs. J2EE

| Feature          | Core Java (J2SE)                                  | J2EE (Java EE)                                 |
| ---------------- | ------------------------------------------------- | ---------------------------------------------- |
| **Full Name** | Java Standard Edition                             | Java Enterprise Edition                        |
| **Core Concepts**| OOPs, Abstraction, Collections, Exception Handling| Dynamic web applications                       |
| **Application Type**| Standalone applications (e.g., Games, Desktop Apps) | Enterprise-level applications (e.g., Amazon)   |
| **Scope** | Contained within a single system                  | Accessible over a network, supports huge libraries|

### Key J2EE Components
* **JDBC**: Java Database Connectivity - connects backend with the database.
* **Servlets**: Accepts requests from the frontend and processes them on the server.
* **JSP**: Java Server Pages.

---

## 2. Fundamental Concepts

### Host Platform
This is where the server runs.
* **Local Host**: Belongs specifically to the current system (e.g., `127.0.0.1`).
* **Remote Host**: Belongs to other systems on the network.

### Port Number
A specific number that helps to connect to a specific database.
* **Oracle**: `1521`
* **MySQL**: `3306`

### URL (Uniform Resource Locator)
Used to locate a specific resource. The standard format for a JDBC URL is:
`main-protocol:sub-protocol://host_name:port-number/database_name`

**Example:**
* `jdbc:mysql://localhost:3306/database_name`
* `jdbc:mysql://127.0.0.1:3306/database_name`

### Design Patterns
An optimized, reusable solution for a commonly recurring problem.

#### Factory Design Pattern
A technique to create the same type of objects. It involves:
1.  **Implementation Logic**: Interfaces and implementation classes.
2.  **Object Creation Logic**: A "Factory" class responsible for creating objects.
3.  **Customer/Client Logic**: The main class that uses the factory to get objects.

---

## 3. API and the JDBC API

### API (Application Programming Interface)
An API allows two applications to communicate with each other. The backbone of an API is **abstraction**, leading to **loose coupling**. JDBC is an example of an API.

### JDBC API
The JDBC API was provided by **Sun Microsystems** as part of the JRE library in the form of a JAR (Java Archive) file. It is designed to establish a connection between a Java application and a database server.

The JDBC API consists of two main packages:
1.  `java.sql`
2.  `javax.sql`

The API itself only contains **Interfaces** and a **Factory class**. The actual implementation classes are provided by the respective database vendors (e.g., Oracle, MySQL).

### JDBC API Interfaces
All these interfaces are present inside the `java.sql` package.

1.  **`Connection` Interface**: Helps to establish the connection between the Java application and the database server.
2.  **`Statement` Interface**: Helps to create an environment to execute SQL queries.
3.  **`PreparedStatement` Interface**: Extends the `Statement` interface. It also helps to execute SQL queries.
4.  **`ResultSet` Interface**: Helps to get the result from buffer/temporary memory after executing SQL queries.

### JDBC API Factory Class

* **`DriverManager`**: This is the only factory class in the JDBC API. It is a utility class that helps in creating objects of implementation classes provided by the database vendors. It is present in the `java.sql` package.

---

## 4. JDBC Drivers (Implementation Classes)

These are the implementation classes provided by database vendors.
* **Oracle Driver FQCN**: `oracle.jdbc.driver.OracleDriver`
* **MySQL Driver FQCN**: `com.mysql.cj.jdbc.Driver`

> **FQCN (Fully Qualified Class Name)**: Just like `java.util.Scanner` or `java.util.ArrayList`, the driver class also has a fully qualified name that must be used.

---

## 5. The 5 Steps of JDBC

There are 5 core steps to establish a connection between a Java application and a database.

1.  **Loading and Registering the Driver**
2.  **Establishing the Connection**
3.  **Creating a Platform for SQL Queries**
4.  **Executing the Queries and Generating the Result**
5.  **Closing the Costly Resources**
    ### Step 1: Loading and Registering the Driver
    
    In this step, we load the driver class provided by the database vendor into the JVM memory. This is done using the static method `forName()` from the `Class` class.
    
    **Syntax:**
    ```java
    Class.forName("Fully Qualified Class Name");

> This method can throw a `ClassNotFoundException`.

### Step 2: Establishing the Connection

This step connects the Java application to the database. To do this, we need an object of the `Connection` interface. This object is created and returned by the `getConnection()` factory method, which is present in the `DriverManager` class.

There are 3 overloaded `getConnection()` methods:

1.  `Connection getConnection(String url)`
    
2.  `Connection getConnection(String url, Properties info)`
    
3.  `Connection getConnection(String url, String user, String password)`
    

### Step 3: Creating a Platform to Execute SQL Queries

A platform is created in the Java program to execute SQL queries. This can be done using either the `Statement` or `PreparedStatement` interface.

To create an object for the `Statement` interface, we use the `createStatement()` method, which is present in the `Connection` interface.

**Syntax:**

Java

    Statement st = connection.createStatement();

### Step 4: Executing Queries

There are different types of SQL queries:

*   **DQL (Data Query Language)**: `SELECT`
    
*   **DML (Data Manipulation Language)**: `INSERT`, `UPDATE`, `DELETE`
    

The `Statement` and `PreparedStatement` interfaces provide three different methods to execute these queries:

1.  **`boolean execute(String query)`**: Executes both DQL and DML queries. Returns `true` if the query returns a `ResultSet` (like a `SELECT` statement), and `false` if it returns an update count or nothing.
    
2.  **`int executeUpdate(String query)`**: Executes only DML queries (`INSERT`, `UPDATE`, `DELETE`). It returns an integer representing the number of rows affected by the query.
    
3.  **`ResultSet executeQuery(String query)`**: Executes only DQL (`SELECT`) queries. It returns an object of `ResultSet`.
    

#### Working with `ResultSet`

The `ResultSet` object is used to get the data from the buffer memory after a query is executed. It is part of the `java.sql` package. It contains methods like `next()` to move the cursor to the next row and `getXXX()` methods to retrieve data from columns.

*   **`getXXX(String columnName)`**: This method retrieves data from the specified column. `XXX` corresponds to the data type (e.g., `getString()`, `getInt()`).
    
    *   Example: `rs.getString("Name");`
        
    *   Example: `rs.getInt("ID");`
        

### Step 5: Closing the Costly Resources

It is crucial to close all the resources like `Connection`, `Statement`, and `ResultSet` to release the database and memory resources. This is typically done in a `finally` block to ensure they are closed even if an exception occurs.

* * *

## 6\. `PreparedStatement` vs. `Statement`

`PreparedStatement` extends the `Statement` interface. It is generally preferred over `Statement` because it overcomes several drawbacks.

### Drawbacks of `Statement` Interface

1.  The SQL query is compiled every time it is executed, which hits the database repeatedly and affects performance.
    
2.  It is vulnerable to **SQL Injection**.
    

#### SQL Injection

This is a security vulnerability where an attacker can interfere with the queries that an application makes to its database. It involves providing unrelated or malicious information in the query, which can result in fetching the entire table's data or unauthorized access.

### Advantages of `PreparedStatement`

`PreparedStatement` overcomes the drawbacks of `Statement`.

1.  The SQL query is pre-compiled only once and can be executed repeatedly with different parameters, leading to better performance.
    
2.  It prevents SQL Injection by using placeholders (`?`).
    

#### Placeholders (`?`)

A placeholder is a symbol (`?`) used in a `PreparedStatement` query that holds a place for a value. These are used when dealing with dynamic, user-defined data. The actual values are set on the `PreparedStatement` object using `setXXX()` methods before execution.

* * *

## 7\. JDBC Transactions

A transaction is a single logical unit of work, which can be composed of multiple queries. The backbone of transactions is the **ACID** properties (Atomicity, Consistency, Isolation, Durability).

By default, JDBC connections are in **auto-commit mode**, meaning each SQL statement is treated as a transaction and is automatically committed to the database.

### Transaction Management

We can disable auto-commit mode to group multiple statements into a single transaction.

*   **`void setAutoCommit(boolean autoCommit)`**: A method in the `Connection` interface to enable or disable auto-commit mode.
    
    *   `connection.setAutoCommit(false);` // Disables auto-commit
        
*   **`void commit()`**: A predefined method in the `Connection` interface. It makes all changes made since the previous commit/rollback permanent.
    
*   **`void rollBack()`**: A predefined method in the `Connection` interface. It is used to undo all the changes in the current transaction.
    
*   **`Savepoint`**: An interface used to create a point within the current transaction to which you can later roll back.
    
    *   `Savepoint setSavepoint(String name)`: Creates a savepoint.
        
    *   `void rollback(Savepoint savepointName)`: Rolls back the transaction to a specific savepoint.
        

* * *

## Appendix: Example Table Schema

### `STUDENT` Table

| Column | Constraints | Data Type |
| --- | --- | --- |
| SID | PRIMARY KEY | INT |
| NAME | NOT NULL | VARCHAR(45) |
| PHONE | NOT NULL, UNIQUE | BIGINT |
| EMAIL | NOT NULL, UNIQUE | VARCHAR(45) |
| BRANCH | NOT NULL | VARCHAR(45) |
| LOCATION | NULL | VARCHAR(45) |
| PASSWORD | NOT NULL | VARCHAR(45) |
| DATE | NOT NULL | SYSDATE |
