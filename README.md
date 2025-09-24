# Patient Appointment Manager

A simple Spring Boot application to manage patients and their appointments. This project demonstrates full CRUD operations, database integration, and a RESTful API design. It’s built for showcasing backend development skills in Java and Spring Boot.

---

## Features

* **Manage Patients**

    * Create, Read, Update, Delete (CRUD)

* **Manage Appointments**

    * CRUD operations with a relationship to patients

* **In-memory H2 Database** for testing and development

* **RESTful API endpoints** for easy integration with any frontend

---

## Technologies Used

* Java 17
* Spring Boot 3.x
* Spring Data JPA
* Spring Web
* Lombok
* H2 Database
* Maven
* Postman (for API testing)

---

## Project Structure

```
src
└── main
    └── java
        └── com.example.patientmanager
            ├── controller        # REST Controllers (Patient & Appointment)
            ├── entity            # JPA Entities (Patient & Appointment)
            ├── repository        # Spring Data JPA Repositories
            └── PatientAppointmentManagerApplication.java
```

---

## Getting Started

### Prerequisites

* Java 17+
* Maven
* IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Steps to Run

1. **Clone the repository**

```bash
git clone https://github.com/Dineshd20/Patient_Appointment_Manager.git
cd Patient_Appointment_Manager
```

2. **Build the project**

```bash
mvn clean install
```

3. **Run the application**

```bash
mvn spring-boot:run
```

4. **Access APIs**

* Patients → `http://localhost:8080/patients`
* Appointments → `http://localhost:8080/appointments`
* H2 Console → `http://localhost:8080/h2-console`

    * JDBC URL: `jdbc:h2:mem:testdb`
    * User: `sa`
    * Password: *(leave empty)*

---

## API Endpoints (Postman Examples)

**Patients:**

* `GET /patients` → Get all patients
* `POST /patients` → Create a patient
* `PUT /patients/{id}` → Update a patient
* `DELETE /patients/{id}` → Delete a patient

**Appointments:**

* `GET /appointments` → Get all appointments
* `POST /appointments` → Create an appointment
* `PUT /appointments/{id}` → Update an appointment
* `DELETE /appointments/{id}` → Delete an appointment

---

## Next Steps / Improvements

* Add frontend (React/Angular/Thymeleaf)
* Add global exception handling for cleaner API responses
* Optional: Add JWT authentication for security
