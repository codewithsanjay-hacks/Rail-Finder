# 🚆 Rail Finder – Railway Search Application

A Java Spring Boot-based railway search application that allows users to retrieve train information using source and destination station names and station codes. The application provides RESTful APIs and uses MySQL for storing and managing railway data.

## 🎯 Project Overview

Rail Finder is a backend application developed to simplify railway information retrieval.

Users can search for train information based on station names and station codes. The application follows a layered architecture using Spring Boot, Spring Data JPA, and Hibernate to organize business logic and database operations.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Data JPA | Database interaction |
| Hibernate | Object-relational mapping (ORM) |
| MySQL | Relational database |
| Maven | Dependency management and build |

## ✨ Key Features

- **Search by Station Name:** Search for trains using source and destination station names.
- **Search by Station Code:** Retrieve train information using station codes.
- **RESTful APIs:** Provides endpoints for retrieving, adding, and searching train information.
- **JPA Entity Relationships:** Manages relationships between railway entities.
- **MySQL Integration:** Stores and retrieves railway information.
- **Layered Architecture:** Organizes application components into Controller, Service, Repository, and Entity layers.

## 🏗️ Application Architecture

The application follows the Controller-Service-Repository architecture.

```text
             Client Request
                   |
                   v
              Controller
                   |
                   v
                Service
                   |
                   v
               Repository
                   |
                   v
                MySQL DB
```

### Layer Responsibilities

- **Controller:** Handles incoming HTTP requests and sends API responses.
- **Service:** Contains application business logic.
- **Repository:** Performs database operations using Spring Data JPA.
- **Entity:** Represents database tables and their relationships.

## 🔗 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/trains` | Retrieve all trains |
| POST | `/trains` | Add a new train |
| GET | `/search/by-Name` | Search trains by station name |
| GET | `/search/by-code` | Search trains by station code |

## 📂 Project Structure

```text
Rail-Finder/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── .../
│       │       ├── controller/
│       │       ├── service/
│       │       ├── repository/
│       │       └── entity/
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## ⚙️ Getting Started

### Prerequisites

Make sure the following tools are installed:

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA or any Java IDE

### Installation and Setup

**1. Clone the repository**

```bash
git clone https://github.com/codewithsanjay-hacks/Rail-Finder.git
```

**2. Navigate to the project directory**

```bash
cd Rail-Finder
```

**3. Configure the MySQL database**

Create a MySQL database and configure the database connection details in `src/main/resources/application.properties`.

Use your own database username and password. Do not commit real credentials to GitHub.

**4. Run the application**

```bash
mvn spring-boot:run
```

The Spring Boot application will start on the configured server port.

## 🎓 Concepts Applied

- Object-Oriented Programming (OOP)
- Java Application Development
- Spring Boot Fundamentals
- REST API Development
- Controller-Service-Repository Architecture
- Object-Relational Mapping (ORM)
- Spring Data JPA
- Hibernate Entity Relationships
- MySQL Database Integration
- Maven Dependency Management

## 👨‍💻 Author

**Sanjay P Achar**

Aspiring Java Developer | Learning Java & Spring Boot

- GitHub: [codewithsanjay-hacks](https://github.com/codewithsanjay-hacks)
- LinkedIn: [Sanjay P Achar](https://linkedin.com/in/sanjay-p-achar)

---

⭐ If you find this project useful, consider giving it a star!
