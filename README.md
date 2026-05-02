# Hibernate Maven Project

This project demonstrates the use of Hibernate ORM with a Maven-based Java application. The application performs CRUD operations on a `Course` entity.

## Features
- Insert a new course record into the database.
- View a course record by its ID.

## Prerequisites
- Java 11 or higher
- Maven
- MySQL database

## Setup
1. Clone the repository or download the project.
2. Update the `hibernate.cfg.xml` file with your MySQL database credentials.
3. Run the following Maven command to build the project:
   ```
   mvn clean install
   ```
4. Execute the `ClientDemo` class to interact with the application.

## Database
- Database Name: `fsadexam`
- Table: `course`

## Dependencies
- Hibernate Core
- MySQL Connector
- JUnit

## Author
- Developed for FSAD Skill Exam.