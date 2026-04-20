# Vehicle Registration System

A simple Java application using JDBC to manage vehicle registration records in a MySQL database.

## Project Structure

```
vehicle-registration-system/
├── src/
│   ├── com/vehicle/
│   │   ├── Main.java
│   │   ├── DatabaseConnection.java
│   │   ├── Vehicle.java
│   │   ├── VehicleDAO.java
│   │   └── VehicleRegistrationSystem.java
├── lib/
│   └── mysql-connector-java-8.0.33.jar
└── README.md
```

## Prerequisites

1. **MySQL Server**: Installed and running.
2. **Database Setup**:
   - Create a database named `vehicle_db`.
   - Create a table named `vehicles` using the following SQL:
   ```sql
   CREATE DATABASE vehicle_db;
   USE vehicle_db;

   CREATE TABLE vehicles (
       id INT AUTO_INCREMENT PRIMARY KEY,
       registration_number VARCHAR(20) UNIQUE NOT NULL,
       owner_name VARCHAR(100) NOT NULL,
       vehicle_type VARCHAR(50),
       model VARCHAR(50)
   );
   ```
3. **JDBC Driver**: Place the `mysql-connector-java-8.0.33.jar` in the `lib/` folder.

## How to Compile and Run

### Compiling
Navigate to the root of the project (`vehicle-registration-system/`) and run:
```bash
javac -cp ".;lib/*" -d bin src/com/vehicle/*.java
```

### Running
```bash
java -cp "bin;lib/*" com.vehicle.Main
```

## Configuration
Update the database credentials in `src/com/vehicle/DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```
