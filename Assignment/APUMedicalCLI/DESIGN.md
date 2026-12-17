# APU Medical Centre Appointment System: Design Notes

## Run
`javac *.java` then `java Main` (JDK 11 or later). First login: admin@apu.my / admin123.

## Class diagram
```mermaid
classDiagram
  Entity <|.. User
  Entity <|.. Appointment
  User <|-- Manager
  User <|-- Staff
  User <|-- Doctor
  User <|-- Customer
  Menu <|-- ManagerMenu
  Menu <|-- StaffMenu
  Menu <|-- DoctorMenu
  Menu <|-- CustomerMenu
  Clinic *-- DataStore
  DataStore o-- Entity
  Menu --> Clinic
  Menu --> Console
  Appointment --> User : customer, doctor, staff
```

## OOP concepts
| Concept | Where | Why |
|---|---|---|
| Abstraction | `User`, `Menu`, `Entity` | Define what is common without fixing the details |
| Inheritance | Four user roles, four menus | Shared code is written once |
| Polymorphism | `createMenu()`, `role()`, `Doctor.extra()` | Login needs no role checks to open the right menu |
| Encapsulation | Private fields; `Appointment.assign/complete/pay` | Status can only change in a valid order |
| Generics | `DataStore<T extends Entity>` | One file handler for every record type |
| Composition | `Clinic` owns two `DataStore`s | Keeps storage apart from business rules |
| Exception handling | `Menu.run`, `Main` | Invalid input shows a message and the system keeps running |

## Workflow
BOOKED (staff) → ASSIGNED (staff) → COMPLETED (doctor) → PAID (staff), then or before payment the customer comments.

## Assumptions and limits
Booking is done by staff, as in Table 1.0. Passwords are stored in plain text, which is a limitation worth stating. There is no appointment cancellation.
