# JDBC Console Project

This project demonstrates:

- Connecting Java to MySQL using JDBC
- CRUD operations on TASKS table
- DriverManager, Connection, PreparedStatement, ResultSet usage

## How to Run

1. Ensure MySQL server is running.
2. Update `JDBC.java` with your database credentials.
3. Compile:
 javac -cp ".;lib/mysql-connector-j-9.6.0.jar" JDBC.java
4. Run:
 java -cp ".;lib/mysql-connector-j-9.6.0.jar" JDBC
