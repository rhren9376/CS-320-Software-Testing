# Module 6 – Project One: Unit Testing and Software Quality Assurance

Southern New Hampshire University

CS 320 – Software Testing, Automation, and Quality Assurance

## Overview

This module focuses on combining previously developed application services and automated unit tests into a comprehensive software testing project that verifies customer-defined requirements.

## Coursework

- Project One: Contact, Task, and Appointment Services

## Skills Demonstrated

- Java application development
- Automated JUnit testing
- Requirements-based testing
- Regression testing
- Boundary value analysis
- Positive and negative testing
- Exception handling
- Input validation
- Data encapsulation
- Defensive copying
- Code coverage analysis
- Software quality assurance

## Project One – Grand Strand Systems

Developed three Java-based back-end application services for a mobile application based on customer-defined software requirements.

Combined the Contact, Task, and Appointment Service milestones into a single project containing six production classes and six automated JUnit test classes.


## Project Components

[View Complete Project One Source Code](./CS320_ProjectOne)

### Contact Service

- [Contact.java](./CS320_ProjectOne/src/contact/Contact.java)
- [ContactService.java](./CS320_ProjectOne/src/contact/ContactService.java)
- [ContactTest.java](./CS320_ProjectOne/src/contact/ContactTest.java)
- [ContactServiceTest.java](./CS320_ProjectOne/src/contact/ContactServiceTest.java)

### Task Service

- [Task.java](./CS320_ProjectOne/src/taskservice/Task.java)
- [TaskService.java](./CS320_ProjectOne/src/taskservice/TaskService.java)
- [TaskTest.java](./CS320_ProjectOne/src/taskservice/TaskTest.java)
- [TaskServiceTest.java](./CS320_ProjectOne/src/taskservice/TaskServiceTest.java)

### Appointment Service

- [Appointment.java](./CS320_ProjectOne/src/appointment/Appointment.java)
- [AppointmentService.java](./CS320_ProjectOne/src/appointment/AppointmentService.java)
- [AppointmentTest.java](./CS320_ProjectOne/src/appointment/AppointmentTest.java)
- [AppointmentServiceTest.java](./CS320_ProjectOne/src/appointment/AppointmentServiceTest.java)


## Final Testing Results

| Service | JUnit Tests | Package Coverage | Production Code Coverage |
|---------|-------------|------------------|--------------------------|
| Contact Service | 29 | 91.2% | 100% |
| Task Service | 24 | 88.4% | 100% |
| Appointment Service | 23 | 93.7% | 100% |
| Total | 76 | 91.0% | 100% |

- Total tests executed: 76
- Successful tests: 76
- Test failures: 0
- Test errors: 0
- Execution time: 2.585 seconds
- Overall instruction coverage: 91.0%
- Production code instruction coverage: 100%

The overall instruction coverage includes both production code and test classes. All six production classes achieved 100% instruction coverage. These results demonstrate strong testing coverage but do not guarantee the absence of software defects.

## Technologies and Tools

- Java
- Eclipse IDE
- JUnit 5
- EclEmma / JaCoCo
- Java Collections Framework
- Git
- GitHub
