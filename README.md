# 🏥 Hospital Management System

A RESTful API built with Spring Boot for managing hospital operations including patient and doctor records.

## 📋 Table of Contents
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [API Documentation](#api-documentation)
- [Contributing](#contributing)

## ✨ Features

- **Patient Management**: Complete CRUD operations for patient records
- **Doctor Management**: Complete CRUD operations for doctor records
- **DTO Pattern**: Secure data transfer with request/response DTOs
- **Swagger Integration**: Interactive API documentation
- **RESTful Design**: Following REST principles and best practices
- **Input Validation**: Comprehensive validation on all endpoints
- **Error Handling**: Proper HTTP status codes and error messages

## 🛠️ Tech Stack

- **Java**: 21
- **Spring Boot**: 3.5.10
- **Maven**: Build automation
- **Springdoc OpenAPI**: 2.8.15 (Swagger UI)
- **Postman**: API testing

## 📁 Project Structure
```
hospital-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── hospital/
│   │   │           └── management/
│   │   │               ├── controller/
│   │   │               │   ├── PatientController.java
│   │   │               │   └── DoctorController.java
│   │   │               ├── service/
│   │   │               │   ├── PatientService.java
│   │   │               │   └── DoctorService.java
│   │   │               ├── model/
│   │   │               │   ├── Patient.java
│   │   │               │   └── Doctor.java
│   │   │               ├── dto/
│   │   │               │   ├── PatientRequestDTO.java
│   │   │               │   ├── PatientResponseDTO.java
│   │   │               │   ├── DoctorRequestDTO.java
│   │   │               │   └── DoctorResponseDTO.java
│   │   │               └── ManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+
- Your favorite IDE (IntelliJ IDEA recommended)

### Installation

1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/hospital-management.git
cd hospital-management
```

2. Build the project
```bash
mvn clean install
```

3. Run the application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8082`

## 📡 API Endpoints

### Patient Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/patients` | Get all patients |
| GET | `/patients/{id}` | Get patient by ID |
| POST | `/patients` | Create new patient |
| PATCH | `/patients/{id}` | Update patient partially |
| DELETE | `/patients/{id}` | Delete patient |

### Doctor Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/doctors` | Get all doctors |
| GET | `/doctors/{id}` | Get doctor by ID |
| POST | `/doctors` | Create new doctor |
| PATCH | `/doctors/{id}` | Update doctor partially |
| DELETE | `/doctors/{id}` | Delete doctor |

### Sample Request - Create Patient
```json
POST /patients
{
    "name": "John Doe",
    "age": 35,
    "disease": "Fever",
    "email": "john@example.com"
}
```

### Sample Response
```json
{
    "id": 1,
    "name": "John Doe",
    "disease": "Fever"
}
```

*Note: Sensitive information like email is hidden in the response for security.*

## 📚 API Documentation

Access the interactive Swagger UI documentation at:
```
http://localhost:8082/swagger-ui/index.html
```

Features:
- Try out APIs directly from the browser
- View request/response schemas
- See detailed endpoint descriptions

## 🔒 Security Features

- **DTO Pattern**: Sensitive data (email, salary) is not exposed in responses
- **Data Validation**: Input validation on all endpoints
- **Proper HTTP Status Codes**: Meaningful status codes for all operations

## 🧪 Testing

You can test the APIs using:

1. **Swagger UI**: Interactive testing at `/swagger-ui/index.html`
2. **Postman**: Import the collection from the repository
3. **cURL**: Command-line testing

### Example with cURL
```bash
# Get all patients
curl http://localhost:8082/patients

# Create a patient
curl -X POST http://localhost:8082/patients \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","age":35,"disease":"Fever","email":"john@example.com"}'
```

## 🎯 Future Enhancements

- [ ] Database integration (H2/MySQL)
- [ ] Spring Security + JWT authentication
- [ ] Appointment management system
- [ ] Doctor-Patient relationship mapping
- [ ] Prescription management
- [ ] Medical records storage

## 👨‍💻 Author

**Your Name**
- GitHub: [@YOUR_USERNAME](https://github.com/YOUR_USERNAME)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/YOUR_PROFILE)

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🙏 Acknowledgments

- Spring Boot Documentation
- Swagger/OpenAPI
- Stack Overflow Community

---

⭐ If you found this project helpful, please give it a star!
