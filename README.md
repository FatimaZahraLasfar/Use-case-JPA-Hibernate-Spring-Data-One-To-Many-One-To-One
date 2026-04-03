# JPA, Hibernate, and Spring Data Use Case: Hospital Management System

This repository contains a Spring Boot application designed to demonstrate the implementation of JPA entity relationships, specifically `One-to-Many`, `Many-to-One`, and `One-to-One`, within a simple hospital management context. It utilizes Spring Data JPA, Hibernate, and an in-memory H2 database.

## Core Concepts Demonstrated

*   **JPA Entity Relationships**:
    *   **One-to-Many**: A `Patient` can have multiple `RendezVous` (appointments). A `Medecin` (doctor) can have multiple `RendezVous`.
    *   **Many-to-One**: A `RendezVous` belongs to one `Patient` and one `Medecin`.
    *   **One-to-One**: A `RendezVous` has one `Consultation`.
*   **Data Seeding**: A `CommandLineRunner` bean is used to populate the H2 database with sample data on application startup, creating patients, doctors, and their associated appointments and consultations.
*   **Service Layer**: A service layer (`IHospitalService` and `HospitalServiceImpl`) abstracts the repository logic.
*   **RESTful API**: A simple REST controller is provided to expose data through a web endpoint.

## Entity Model

The application is built around four main entities:

### `Patient`
Represents a patient in the hospital.
```java
@Entity
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;
    private boolean malade;
    @OneToMany(mappedBy = "patient", fetch = FetchType.LAZY)
    private Collection<RendezVous> rendezVous;
}
```

### `Medecin`
Represents a doctor.
```java
@Entity
public class Medecin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String specialite;
    @OneToMany(mappedBy = "medecin", fetch = FetchType.LAZY)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Collection<RendezVous> rendezVous;
}
```

### `RendezVous` (Appointment)
Represents an appointment, linking a `Patient` and a `Medecin`.
```java
@Entity
public class RendezVous {
    @Id
    private String id; // UUID as String
    private Date date;
    @Enumerated(EnumType.STRING)
    private StatusRDV status;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Patient patient;
    @ManyToOne
    private Medecin medecin;
    @OneToOne(mappedBy = "rendezVous")
    private Consultation consultation;
}
```

### `Consultation`
Represents the details of a consultation that occurred during an appointment.
```java
@Entity
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date dateConsultation;
    private String rapport;
    @OneToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private RendezVous rendezVous;
}
```
*Note: `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` is used to prevent infinite recursion during JSON serialization of bidirectional relationships.*

## Technologies Used

*   Java 17
*   Spring Boot 4.0.5
*   Spring Data JPA
*   Hibernate
*   H2 In-Memory Database
*   Maven
*   Lombok

## Getting Started

### Prerequisites

*   JDK 17 or later
*   Maven

### Running the Application

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/FatimaZahraLasfar/Use-case-JPA-Hibernate-Spring-Data-One-To-Many-One-To-One.git
    cd Use-case-JPA-Hibernate-Spring-Data-One-To-Many-One-To-One
    ```

2.  **Run the application using the Maven wrapper:**
    *   On macOS/Linux:
        ```sh
        ./mvnw spring-boot:run
        ```
    *   On Windows:
        ```sh
        mvnw.cmd spring-boot:run
        ```

The application will start on `http://localhost:8086`.

## Accessing the Application

### REST API

You can view the list of all patients (populated at startup) by making a GET request to:
`http://localhost:8086/patients`

### H2 Database Console

You can access the in-memory H2 database console to browse the tables and data.

1.  Navigate to `http://localhost:8086/h2-console` in your web browser.
2.  Use the following configuration to connect:
    *   **JDBC URL:** `jdbc:h2:mem:hospital`
    *   **User Name:** `sa`
    *   **Password:** (leave empty)

Click "Connect" to view the database schema and the data inserted by the `CommandLineRunner`.
