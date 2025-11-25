# 🌡️ Sensor Monitoring System — Java + JDBC + GUI  
*A Fully Integrated Academic Project with Database Logging, GUI Visualization & Modular Architecture*

## 👥 Team Members & Roles

### 👨‍💻 **Virat Bhatt** — Team Lead & Main System Architect  
Designed and coordinated core system architecture and module integration.

### 🧑‍💼 **Md. Rayyan** — Lead Project Manager & Maintenance Head  
Handled project timelines, documentation, and ensured project stability.

### 👩‍💡 **Adiba Javed** — Ideation & File Structure Lead  
Designed folder organization and contributed to conceptual project direction.

---

## ⭐ Project Overview  
A Java-based sensor monitoring system featuring:

- 📡 Real-time temperature simulation  
- 🗃️ MySQL database storage via JDBC  
- 📝 Local log file (`temperature_log.txt`) for persistence  
- 🖥️ GUI visualization using Java Swing  
- 🏗️ Modular structure for clarity and scalability  

This project mimics an IoT monitoring pipeline.

---

## 📁 Project File Structure  

```
JavaProject/
│
├── actuators/
├── sensors/
├── ui/
│   ├── DashboardUI.java
│   └── SensorPanel.java
│
├── utils/
│   ├── DatabaseManager.java
│   ├── DataLogger.java
│   └── Utility.java
│
├── database/
│   └── sensordb.sql  <-- ⚠️ Important SQL schema file
│
├── pom.xml
├── JavaProject.java
└── README.md
```

---

## 🗃️ Database Folder (Highlighted)

```
database/
└── sensordb.sql
```

### Contents of `sensordb.sql`

```
CREATE DATABASE sensordb;

USE sensordb;

CREATE TABLE temperature_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    value DOUBLE,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

This initializes the database & table for JDBC storage.

---

# 🔌 JDBC Integration Code Snippets

## 1️⃣ Establishing MySQL Connection

```java
private static final String URL = "jdbc:mysql://localhost:3306/sensordb";
private static final String USER = "root";
private static final String PASSWORD = "yourpassword";

public static Connection getConnection() {
    try {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    } catch (Exception e) {
        System.out.println("Database connection failed!");
        e.printStackTrace();
        return null;
    }
}
```

---

## 2️⃣ Inserting Active Temperature Data

```java
public static void storeTemperature(double temp) {
    String query = "INSERT INTO temperature_logs(value) VALUES (?)";

    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setDouble(1, temp);
        stmt.executeUpdate();
        System.out.println("[MySQL] Temperature logged: " + temp);

    } catch (Exception e) {
        System.out.println("Failed to insert data!");
    }
}
```

---

## 📝 File Logging (`temperature_log.txt`)

```java
try (FileWriter fw = new FileWriter("temperature_log.txt", true)) {
    fw.write(LocalDateTime.now() + " - Temp: " + temperature + "\n");
    System.out.println("[FILE] Logged temperature: " + temperature);
} catch (IOException e) {
    e.printStackTrace();
}
```

---

# 🖥️ GUI Snippets (Swing)

## Dashboard Window

```java
JFrame frame = new JFrame("Sensor Dashboard");
frame.setSize(500, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JLabel tempLabel = new JLabel("Temperature: " + temperature + " °C");
tempLabel.setFont(new Font("Arial", Font.BOLD, 22));

frame.add(tempLabel);
frame.setVisible(true);
```

---

## Auto-Updating Dashboard

```java
Timer timer = new Timer(2000, e -> {
    double newTemp = sensor.getTemperature();
    tempLabel.setText("Temperature: " + newTemp + " °C");

    DataLogger.logToFile(newTemp);
    DatabaseManager.storeTemperature(newTemp);
});
timer.start();
```

---

# 🚀 Summary  
This project demonstrates:

- Java GUI development  
- JDBC connectivity  
- Database schema management  
- File-based logging  
- Real-time simulation  
- Clean modular folder structure  
- Clear team roles  

Perfect for academic submission & GUVI review.

---

## 📦 End of Documentation 
