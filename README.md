# Accounts Service

## Overview
The **Accounts Service** is a microservice responsible for managing customer accounts. It provides APIs for account creation, retrieval, updating, and deletion.

## Features
- RESTful APIs for managing accounts  
- Spring Boot with JPA for database interactions  
- Input validation using Java Bean Validation (Jakarta Validation)  
- OpenAPI (Swagger) documentation for API reference  
- Global exception handling for standardized error responses  
- Audit logging using Spring Security’s `AuditorAware`  

## Tech Stack
- **Java 21**  
- **Spring Boot**  
- **Spring Data JPA**  
- **Spring Security**  
- **MySQL**  
- **Swagger (springdoc-openapi)**  
- **Docker**  

## API Endpoints
| Method | Endpoint                   | Description              |
|--------|----------------------------|--------------------------|
| POST   | `/api/v1/accounts/create`  | Create a new account    |
| GET    | `/api/v1/accounts/fetch`   | Retrieve account details |
| PUT    | `/api/v1/accounts/update`  | Update account details  |
| DELETE | `/api/v1/accounts/delete`  | Delete an account       |

## Running the Service
### Prerequisites
- Java 21  
- Maven  
- MySQL  

### Steps to Run Locally
1. Clone the repository:
   ```sh
   git clone https://github.com/Bavigadda-Prudhviraj/accounts_svc.git
   cd accounts_svc
   ```
2. Configure the database in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/accounts_db
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   ```
3. Build and run the application:
   ```sh
   mvn clean install
   mvn spring-boot:run
   ```
4. The service will start on **port 8080**.

## Swagger API Documentation
Once the service is running, you can access the API documentation at:  
👉 [Swagger UI](http://localhost:8080/swagger-ui.html)

## Git Commit Message
```plaintext
feat(accounts-svc): Implement Accounts Microservice

- Developed Accounts microservice with CRUD functionality
- Added DTOs with validation and OpenAPI annotations
- Implemented Global Exception Handling
- Integrated JPA repository for database operations
- Configured audit logging with AuditorAware
- Added constants for account types and status messages
- Implemented API documentation using Swagger
```

## Contributing
Feel free to raise issues or submit pull requests to improve the service.  

## Contact
📧 **Bavigadda Prudhviraj**  
🔗 [LinkedIn](https://www.linkedin.com/in/bavigadda-prudhviraj-822568210/)  
🔗 [GitHub](https://github.com/Bavigadda-Prudhviraj)  

---

🚀 **Happy Coding!**

