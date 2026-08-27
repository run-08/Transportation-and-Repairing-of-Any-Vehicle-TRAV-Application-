# Transportation and Repairing of Any Vehicle (TRAV)

TRAV is a Spring Boot based application designed for transportation and repairing services for vehicles.

The project is currently under development. At this stage, I am focusing on learning and implementing the backend architecture, user registration, customer registration, reactive programming, and MongoDB integration.

---

## Technologies Used

- Java 21
- Spring Boot
- Spring WebFlux
- Spring Data Reactive MongoDB
- MongoDB Atlas
- Maven
- Lombok
- Git & GitHub
- IntelliJ IDEA

---

## Project Structure

```text
TRAV/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── arun/
│       │           └── TRAV/
│       │               │
│       │               ├── DTO/
│       │               │
│       │               ├── Endpoint/
│       │               │
│       │               ├── Exceptions/
│       │               │
│       │               ├── Repository/
│       │               │
│       │               ├── Service/
│       │               │
│       │               ├── Users/
│       │               │
│       │               ├── ServletInitializer.java
│       │               └── TravApplication.java
│       │
│       └── resources/
│           ├── static/
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md