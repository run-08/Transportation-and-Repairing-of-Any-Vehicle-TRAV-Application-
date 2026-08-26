# TRAV — Transportation and Repairing of Any Vehicle

TRAV (Transportation and Repairing of Any Vehicle) is a Spring Boot based application being developed to provide a platform for vehicle transportation and repairing services.

> 🚧 **Status: Under Development**

The current development mainly focuses on the **user registration and customer registration modules**, along with establishing the initial application architecture and reactive database interaction.

---

## 🚀 Current Development

### Implemented So Far

- Spring Boot project setup
- Maven-based dependency management
- Java 21 configuration
- Layered application structure
- User domain model
- Customer domain model
- DTO layer
- REST API endpoints
- Service layer
- Repository layer
- Custom exception classes
- Constructor-based dependency injection
- User existence validation
- Customer existence validation
- MongoDB integration
- MongoDB Atlas integration
- Reactive programming using Project Reactor
- Reactive MongoDB repository approach
- Reactive error handling

---

## 📁 Project Structure

```text
src/
└── main/
    └── java/
        └── com/
            └── arun/
                └── TRAV/
                    ├── DTO/
                    ├── Endpoint/
                    ├── Exceptions/
                    ├── Repository/
                    ├── Service/
                    ├── Users/
                    ├── ServletInitializer.java
                    └── TravApplication.java
