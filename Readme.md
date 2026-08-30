# TRAV Auth Server

The **TRAV Auth Server** is the authentication service of the TRAV distributed system.

It is responsible for authenticating users, securely validating passwords, and generating JWT access tokens using **RSA asymmetric cryptography**.

---

## 🚀 Current Features

- User authentication
- Reactive authentication using Spring WebFlux
- BCrypt password hashing
- Reactive UserDetailsService
- Spring Security configuration
- RSA asymmetric key pair for JWT signing
- JWT generation using RS256
- Role information included in JWT
- Eureka Service Discovery integration
- MongoDB user storage

---

## 🏗️ Authentication Flow

```text
Client
   |
   | POST /auth/login
   | email + password
   v
+----------------------+
|     Auth Server      |
+----------------------+
          |
          v
ReactiveAuthenticationManager
          |
          v
ReactiveUserDetailsService
          |
          v
MongoDB
          |
          v
BCrypt Password Verification
          |
          v
Authentication Successful
          |
          v
JWT Service
          |
          v
RSA Private Key
          |
          v
RS256 JWT Signing
          |
          v
JWT Access Token
          |
          v
Client
```
# Security Architecture
``` text


             RSA Key Pair
            /           \
           /             \
          v               v
   Private Key         Public Key
       🔐                  🔓
        |                   |
        |                   |
   Auth Server       API Gateway /
        |             Microservices
        |                   |
        v                   v
   Sign JWT             Verify JWT