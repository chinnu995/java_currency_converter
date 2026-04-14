# Advanced Currency Converter Application

A full-stack currency converter using Spring Boot 3, MySQL, and Vanilla JS + Tailwind CSS.

## Prerequisites

1.  **Java SDK**: JDK 17 or higher.
2.  **MySQL Server**: Ensure MySQL is installed and running.
3.  **Maven**: For building the project (or use an IDE like IntelliJ IDEA / Eclipse).

## Setup & Configuration

### 1. Database Setup
Open your MySQL Workbench or terminal and create the database:
```sql
CREATE DATABASE currency_converter_db;
```

### 2. Configure Credentials
Open `src/main/resources/application.properties` and update your MySQL username and password:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

## How to Run

### Option A: Using an IDE (Recommended)
1.  Open the project folder (`Java Currency_converter`) in **IntelliJ IDEA** or **Eclipse**.
2.  Wait for the project to import dependencies (Maven).
3.  Locate `src/main/java/com/currencyconverter/CurrencyConverterApplication.java`.
4.  Right-click and select **Run 'CurrencyConverterApplication'**.

### Option B: Using Command Line (If Maven is installed)
1.  Navigate to the project directory.
2.  Build and run the application:
    ```bash
    mvn spring-boot:run
    ```

## Usage
1.  Open your browser and go to: [http://localhost:8080](http://localhost:8080)
2.  **Register** a new account.
3.  **Login** with your credentials.
4.  Use the **Dashboard** to convert currencies and view history.
