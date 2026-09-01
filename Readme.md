# Transportation and Repairing of Any Vehicle (TRAV)

TRAV is a Spring Boot based application designed for transportation and repairing services for vehicles.

The project is currently under development. At this stage, I am focusing on learning and implementing the backend architecture, user registration, customer registration, reactive programming, MongoDB integration, microservices, API Gateway, and JWT based authentication.

---

## Technologies Used

- Java 21
- Spring Boot
- Spring WebFlux
- Spring Data Reactive MongoDB
- MongoDB Atlas
- Spring Security
- JWT
- RSA Asymmetric Cryptography
- Spring Cloud Gateway
- Eureka Service Discovery
- Maven
- Lombok
- Git & GitHub
- IntelliJ IDEA

---

## Authentication and Security

JWT based authentication has been implemented using **Spring Security** and **RSA asymmetric cryptography**.

The authentication architecture consists of:

```text
Client
   |
   | Login
   v
Auth Server
   |
   | Authenticate User
   |
   | BCrypt Password Verification
   |
   | RSA Private Key 🔐
   v
Generate JWT
   |
   v
Client
   |
   | Authorization: Bearer <JWT>
   v
API Gateway
   |
   | RSA Public Key 🔓
   |
   | JWT Validation
   v
User Service