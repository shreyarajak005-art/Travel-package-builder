# Travel Package Builder & Booking Management System

## Stack
- Java 17
- JSP 3.1
- Jakarta Servlet 6.0
- Apache Tomcat 10.1.x
- Maven WAR
- MySQL
- JDBC
- BCrypt
- Bootstrap 5
- HTML5 / CSS3 / JavaScript

## Namespace decision
This project uses `jakarta.servlet.*`, not `javax.servlet.*`, because Tomcat 10.1 uses the Jakarta Servlet 6 API. Do not mix namespaces.

## Environment variables

Windows CMD:
```bat
set TRAVEL_DB_URL=jdbc:mysql://localhost:3306/travel_booking?useSSL=false&serverTimezone=Asia/Kolkata&allowPublicKeyRetrieval=true
set TRAVEL_DB_USER=root
set TRAVEL_DB_PASSWORD=YOUR_MYSQL_PASSWORD
```

PowerShell:
```powershell
$env:TRAVEL_DB_URL="jdbc:mysql://localhost:3306/travel_booking?useSSL=false&serverTimezone=Asia/Kolkata&allowPublicKeyRetrieval=true"
$env:TRAVEL_DB_USER="root"
$env:TRAVEL_DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

## Database

```bat
mysql -u root -p < database\schema.sql
```

## Build

```bat
mvn clean package
```

WAR:
`target\travel-package-system.war`

Copy the WAR into Tomcat's `webapps` folder and start Tomcat:

```bat
%CATALINA_HOME%\bin\startup.bat
```

Open:
`http://localhost:8080/travel-package-system/`

## Current functional features

- responsive travel website
- package listing
- destination search
- package details
- itinerary
- customer registration/login
- BCrypt password hashing
- session authentication
- package booking
- seat availability transaction
- booking history
- booking cancellation
- admin package creation
- admin package deletion
- JDBC prepared statements
- server-side validation

This version intentionally keeps payment integration out of the first runnable build. A real payment gateway can be added later without changing the core booking model.

## Admin
For a college demo, create a normal user and then change that user's role to ADMIN in MySQL:

```sql
UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
```

Do not expose this operation in the public UI.

## Project structure

```text
travel-package-system/
├── pom.xml
├── README.md
├── database/schema.sql
└── src/main/
    ├── java/com/travel/
    │   ├── dao/
    │   ├── filter/
    │   ├── model/
    │   ├── servlet/
    │   └── util/
    └── webapp/
        ├── WEB-INF/web.xml
        ├── css/style.css
        ├── js/app.js
        ├── index.jsp
        ├── login.jsp
        ├── register.jsp
        ├── packages.jsp
        ├── package-details.jsp
        ├── book.jsp
        ├── bookings.jsp
        └── admin.jsp
```
