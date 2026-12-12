Hospital Management System

A web-based Hospital Management System developed using Java, JSP, Servlets, JDBC, MySQL, and Maven. The application helps manage hospital operations, patient information, clinical records, laboratory services, and billing through an organized dashboard.

Features

- User login and registration
- Role and user management
- Patient and staff management
- Doctor and department management
- Appointment and doctor schedule management
- Room, bed, and admission management
- Vitals and medical record management
- Disease and diagnosis management
- Medicine and prescription management
- Laboratory test and order management
- Invoice and payment management

Technologies Used

- Java
- JSP and Servlets
- JDBC
- MySQL
- HTML and CSS
- Apache Tomcat 10.1
- Maven
- Eclipse IDE

Project Structure

HospitalManagementSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/hospital/
│       │       ├── controller/
│       │       ├── dao/
│       │       ├── filter/
│       │       ├── model/
│       │       └── util/
│       ├── resources/
│       └── webapp/
│           ├── css/
│           ├── WEB-INF/
│           ├── login.jsp
│           ├── register.jsp
│           └── index.jsp
├── pom.xml
└── README.md

How to Run

1. Clone this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Configure MySQL and create the hospital database.
4. Configure the database connection in "DBConnection.java" using your local database credentials.
5. Resolve Maven dependencies.
6. Configure Apache Tomcat 10.1.
7. Run the project on the Tomcat server.
8. Open the application in your browser.

Project Purpose

This project was developed to gain practical experience in Java web application development, database connectivity, CRUD operations, and hospital management workflows.

Author

Sakshi Jagtap

GitHub: "SakshiDev24" (https://github.com/SakshiDev24)
