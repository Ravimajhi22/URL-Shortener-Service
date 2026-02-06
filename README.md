🔗 URL Shortener Service
==========================
A backend web application built using Java and Spring Boot that converts long URLs into short, easy-to-share links. The system also tracks the number of times a short URL is accessed and redirects users to the original link.

📌 Project Purpose
=====================
Long URLs are difficult to share and manage, especially on social media and messaging platforms.
This project solves that problem by:
Generating short, unique URLs for long links
Redirecting short URLs to original URLs
Tracking click counts for analytics
Demonstrating real-world backend development using Spring Boot

🛠️ Tools & Technologies Used
=============================
Programming Language: Java 17
Framework: Spring Boot
Database: H2 (In-Memory Database)
Build Tool: Maven
API Documentation: Swagger UI
IDE: Spring Tool Suite (STS) / IntelliJ IDEA / Eclipse

⚙️ Features
============
Generate short URLs using Base62 encoding
Redirect short URL to original URL
Track number of clicks per URL
RESTful API implementation
In-memory database support (H2)
Interactive API testing using Swagger UI

📂 Project Structure
url-shortener
│── pom.xml
│── src
│   └── main
│       ├── java
│       │   └── com.example.urlshortener
│       │       ├── controller
│       │       ├── service
│       │       ├── repository
│       │       ├── model
│       │       └── util
│       └── resources
│           └── application.yml

🚀 How to Run the Project
==========================
1️⃣ Clone the Repository
git clone https://github.com/your-username/url-shortener.git
cd url-shortener
2️⃣ Import into STS
Open Spring Tool Suite
Go to File → Import → Maven → Existing Maven Projects
Select the project folder
Click Finish
3️⃣ Run the Application
Right-click on the project
Select Run As → Spring Boot App
The application will start on:
http://localhost:8080
🌐 API Endpoints
🔹 Create Short URL
POST /api/shorten
Request Body:
{
  "url": "https://www.google.com"
}
Response:

{
  "id": 1,
  "originalUrl": "https://www.google.com",
  "shortCode": "b",
  "shortUrl": "http://localhost:8080/b",
  "clickCount": 0
}
🔹 Redirect to Original URL
============================
GET /{shortCode}
Example:
http://localhost:8080/b
Redirects to:
https://www.google.com
🔹 Get URL Info
GET /api/info/{shortCode}
Returns original URL, click count, and creation date.

📊 Swagger UI
Access interactive API documentation at:
http://localhost:8080/swagger-ui.html

🗄️ H2 Database Console
========================
Access H2 Console:
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:urlshortenerdb
Username: sa
Password: (leave blank)

🎯 Learning Outcomes
====================
REST API development with Spring Boot
Database integration using JPA
URL encoding techniques
API documentation with Swagger
Backend project structuring

🔮 Future Enhancements
==========================
Custom short URL aliases
User authentication
URL expiration feature
Analytics dashboard
Persistent database (MySQL/PostgreSQL)

👨‍💻 Author
==========
Ravi Majhi
Java Backend Developer | Internship Project
