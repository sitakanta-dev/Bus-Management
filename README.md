# 🚌 Bus Reservation System

A simple **Java + MySQL** project for booking bus tickets.  
It allows passengers to book seats on available buses, store booking details in a database, and generate a booking summary.  

---

## 📌 Features  
- Check bus availability (source → destination).  
- Book a ticket with passenger details.  
- Auto-generate **Passenger ID**.  
- Save booking info into MySQL database.  
- Print a booking summary after successful reservation.  

---

## 🏗️ Project Structure  
- **Main.java** → Entry point, handles user input and booking flow.  
- **Bus.java** → Handles bus availability check from database.  
- **Passenger.java** → Captures passenger details, generates Passenger ID, and saves data to DB.  

---

## 🗄️ Database Schema  

### 1. Buses Table  
```sql
CREATE TABLE buses (
    bus_no VARCHAR(20) PRIMARY KEY,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    departure_time DATETIME NOT NULL,
    busid VARCHAR(50) NOT NULL
);
```

### 2. Passengers Table  
```sql
CREATE TABLE passengers (
    passengerid VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    mobileno VARCHAR(15) NOT NULL,
    age INT NOT NULL,
    busid VARCHAR(50) NOT NULL,
    datebooked VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL
);
```

---

## ⚙️ Setup Instructions  

1. Clone this repo:  
   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git
   ```

2. Import project into **IntelliJ IDEA**.  

3. Update **MySQL credentials** in `Passenger.java` and `Bus.java`:  
   ```java
   String url = "jdbc:mysql://localhost:3306/transport";
   String user = "root";
   String password = "yourpassword";
   ```

4. Create the `transport` database in MySQL and run the above **table creation queries**.  

5. Insert sample bus data:  
   ```sql
   INSERT INTO buses VALUES
   ('BUS101', 'Bhubaneswar', 'Puri', 50, '2025-08-20 08:00:00', 'BHUPUR1'),
   ('BUS102', 'Bhubaneswar', 'Cuttack', 45, '2025-08-20 09:30:00', 'BHUCUT2'),
   ('BUS103', 'Puri', 'Cuttack', 40, '2025-08-20 07:45:00', 'PURCUT3');
   ```

6. Run the project.  

---

## ▶️ Example Execution  
```text
Enter destination and current location (e.g., Bhubaneswar Puri):
Bhubaneswar Puri

Enter Passenger details:
Name: Biswa Rout
Mobile No: 4485564848
Age: 21
Source: Bhubaneswar
Destination: Puri
Generated Passenger ID: BHUPURBR1
Date booked (dd-mm-yyyy): 20-8-2025
Amount: 500

Passenger details saved successfully in database.

--- Booking Summary ---
Passenger ID: BHUPURBR1
Name: Biswa Rout
Mobile: 4485564848
Age: 21
Source: Bhubaneswar
Destination: Puri
Bus ID: BHUPUR1
Date Booked: 20-8-2025
Amount: 500
-----------------------
```

---

## 🛠️ Technologies Used  
- **Java (JDK 8+)**  
- **IntelliJ IDEA**  
- **MySQL 8.0+**  
- **JDBC**  

---

## 👨‍💻 Author  
Developed by Sitakanta ✨  
