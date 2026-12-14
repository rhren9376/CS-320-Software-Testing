# CS 320 – Software Testing, Automation, and Quality Assurance

## Southern New Hampshire University (SNHU)

**Student:** Richard Hren  
**Course:** CS 320 – Software Testing, Automation, and Quality Assurance

---

## Course Overview

This course focuses on software testing principles, automated unit testing, requirements validation, software quality assurance, and the importance of incorporating testing throughout the software development life cycle.

Throughout this course, I developed Java-based application services, implemented automated JUnit tests, evaluated code coverage, and applied software testing techniques to verify customer-defined requirements.

This repository documents my coursework, technical development, projects, and practical application of software testing and quality assurance principles.

---

## Repository Structure

| Module | Topic |
|--------|-------|
| [Module 1](./Module-1) | Introduction to Software Testing |
| [Module 2](./Module-2) | Software Testing Techniques |
| [Module 3](./Module-3) | Unit Testing and Contact Service |
| [Module 4](./Module-4) | Task Service and Unit Testing |
| [Module 5](./Module-5) | Appointment Service and Unit Testing |
| [Module 6](./Module-6) | Project One – Unit Testing and Software Quality Assurance |
| [Module 7](./Module-7) | Project Two – Summary and Reflections |
| [Module 8](./Module-8) | Software Testing Automation and Portfolio Reflection |

---

## Major Projects

### Project One – Grand Strand Systems

Developed three Java-based back-end application services for a mobile application based on customer-defined software requirements.

The project includes:

- Contact Service and Contact Object
- Task Service and Task Object
- Appointment Service and Appointment Object
- Six production Java classes
- Six automated JUnit test classes
- Comprehensive input validation
- In-memory data management
- Exception handling
- Defensive copying
- Automated requirements verification

[View Project One – Module 6](./Module-6)

[View Complete Project One Source Code](./Module-6/CS320_ProjectOne)

### Project Two – Summary and Reflections Report

Developed a comprehensive report evaluating the effectiveness, technical accuracy, efficiency, and quality of the software testing strategies implemented throughout Project One.

Key areas of evaluation included:

- Alignment with software requirements
- Automated unit testing effectiveness
- Code coverage analysis
- Technically sound code
- Efficient software development
- Software testing techniques and applications
- Professional caution and discipline
- Identification and prevention of testing bias
- Responsible technical debt management

[View Project Two – Module 7](./Module-7)

---

## Module Eight – Required Portfolio Artifacts

### Project One – Contact Service

The following Java source code and automated JUnit test files demonstrate my ability to develop functional software and create unit tests to uncover errors and verify customer-defined requirements.

- [Contact.java](./Module-6/CS320_ProjectOne/src/contact/Contact.java)
- [ContactService.java](./Module-6/CS320_ProjectOne/src/contact/ContactService.java)
- [ContactTest.java](./Module-6/CS320_ProjectOne/src/contact/ContactTest.java)
- [ContactServiceTest.java](./Module-6/CS320_ProjectOne/src/contact/ContactServiceTest.java)

### Additional Project One Components

- [Task Service Source Code and Tests](./Module-6/CS320_ProjectOne/src/taskservice)
- [Appointment Service Source Code and Tests](./Module-6/CS320_ProjectOne/src/appointment)

### Project Two – Summary and Reflections Report

The completed report demonstrates my ability to analyze software testing approaches, evaluate testing effectiveness, and apply appropriate testing strategies to meet software requirements.

[View Project Two Summary and Reflections Report](./Module-7/CS%20320%20Project%20Two%20Summary%20and%20Reflections%20Report.docx)

---

## Final Project Testing Results

| Service | JUnit Tests | Package Instruction Coverage | Production Instruction Coverage |
|---------|-------------|------------------------------|--------------------------------|
| Contact Service | 29 | 91.2% | 100% |
| Task Service | 24 | 88.4% | 100% |
| Appointment Service | 23 | 93.7% | 100% |
| **Total** | **76** | **91.0%** | **100%** |

### Test Execution Summary

- Total tests executed: 76
- Successful tests: 76
- Test failures: 0
- Test errors: 0
- Test success rate: 100%
- Overall instruction coverage: 91.0%
- Production code instruction coverage: 100%
- Test execution time: 2.585 seconds

All six production classes achieved 100% instruction coverage, with 458 of 458 production instructions covered.

The overall project coverage includes both production and test classes. These results demonstrate strong testing coverage and successful execution of the implemented tests but do not guarantee the absence of software defects.

---

## Technologies and Tools

- Java
- Eclipse IDE
- JUnit 5
- EclEmma / JaCoCo
- Java Collections Framework
- Object-Oriented Programming
- Microsoft Word
- Git
- GitHub

---

## Skills Developed

- Software testing and quality assurance
- Automated unit testing
- Requirements-based testing
- Regression testing
- Boundary value analysis
- Positive and negative testing
- Static and dynamic testing
- Input validation
- Exception handling
- Object-oriented software development
- Data encapsulation
- Defensive copying
- Code coverage analysis
- Software defect identification
- Technical documentation
- Technical debt management
- Software development life cycle (SDLC)
- Software testing automation
- Continuous integration and continuous deployment (CI/CD) concepts
- Behavior-driven development (BDD) concepts

---

## Module Eight – Final Portfolio Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can ensure that my software is functional and secure by incorporating testing, validation, and secure coding practices throughout the software development life cycle rather than waiting until development is complete. This includes reviewing software requirements, implementing input validation, handling exceptions appropriately, conducting code reviews, and developing automated tests that evaluate both expected and unexpected application behavior.

Throughout this course, I applied these principles while developing the Contact, Task, and Appointment Services. I created JUnit tests to verify valid inputs, reject invalid and null values, enforce unique identifiers, evaluate field length restrictions, and verify that service operations functioned according to customer-defined requirements. I also implemented defensive copying within the Appointment class to prevent unintended modification of stored appointment dates.

My completed Project One included 76 automated JUnit tests, all of which executed successfully with zero failures or errors. Using EclEmma and JaCoCo, I measured an overall instruction coverage of 91.0%, with all six production classes achieving 100% instruction coverage. Although these results demonstrate the effectiveness of my testing approach, I recognize that successful tests and high code coverage do not guarantee that software is completely free of defects or security vulnerabilities.

In future development projects, I would continue using automated regression testing, static code analysis, dependency vulnerability assessments, manual code reviews, and continuous integration practices to identify potential issues early and verify that subsequent changes do not compromise existing functionality or security.

### How do I interpret user needs and incorporate them into a program?

I interpret user needs by carefully reviewing customer requirements, identifying the expected functionality, and translating those requirements into specific, measurable, and testable software behaviors. Understanding what the customer expects is essential because software can function correctly from a technical perspective while still failing to satisfy its intended purpose.

For Project One, Grand Strand Systems provided specific requirements for the Contact, Task, and Appointment Services. These requirements established restrictions involving unique identifiers, maximum field lengths, required information, and acceptable appointment dates. For example, contact identifiers could not exceed ten characters, phone numbers were required to contain exactly ten digits, and appointment dates could not occur in the past.

I incorporated these requirements directly into the Java classes through validation logic, constructors, methods, and exception handling. I then developed corresponding JUnit tests to verify that the implemented functionality satisfied the requirements and appropriately rejected invalid inputs.

My professional experience in industrial automation has reinforced the importance of understanding user and operational requirements before developing a technical solution. Whether designing software or implementing an automated manufacturing system, I must understand the intended operation, identify constraints, evaluate potential failure conditions, and verify that the completed solution meets the needs of its users.

