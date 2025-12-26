# journal
Final Project — Journal API
1) Project Description

Journal API is a REST API for an educational system that manages courses, modules, lessons, assignments, submissions, grades, announcements, study groups, course enrollments, and a calendar.

The project is implemented using Spring Boot with JWT authentication, Liquibase migrations, and PostgreSQL.

Project goal at the exam:

Demonstrate CRUD operations, search/view endpoints, and “report-style” queries

Show the connection between the application and the database

Explain the architecture, business rules, validation, and security

2) Technology Stack

Java 21

Spring Boot 4

Spring Security + JWT

Spring Data JPA (Hibernate)

PostgreSQL

Liquibase

Gradle

Mappers

Dto

Services

Postman

3) Architecture

Layered architecture:

Controller → Service → Repository → Database
DTO ↔️ Mapper ↔️ Entity


Controller — REST endpoints (/api/...), @PreAuthorize

Service — business logic (create/update/delete + validations)

Repository — data access layer (JPA)

Entity — database tables

DTO — API input/output models

Security — JWT filter, roles, and @PreAuthorize

4) Functionality (What Is Implemented and Demonstrated)
   Core CRUD Operations create / get / update / delete / put

Courses: create / get / update / delete

Modules: create / get / update / delete (linked to course)

Lessons: create / get / update / delete (linked to module)

Assignments: create / get / update / delete (linked to lesson or course, depending on the model)

Submissions: create / update / change status

Grades: grading a submission

Announcements: course announcements

Enrollments: student enrollment into courses

Calendar Events: course/group events

Study Groups: academic groups

Validation

DTOs are validated using jakarta.validation (e.g., @NotNull).

Example:
When calling POST /api/modules, the field courseId is mandatory.

5) Database (Tables, Relations, Constraints)

Liquibase migrations create tables and constraints.

Main Tables

users, roles, user_roles

courses

modules

lessons

assignments

submissions

grades

announcements

enrollments

calendar_events

study_groups

Key Relationships (How to Explain)

courses (1) → (many) modules

modules (1) → (many) lessons

assignments (1) → (many) submissions

submissions (1) → (1) grades
(or 1 → many if multiple grades are allowed, depending on the schema)

courses (1) → (many) announcements

courses (1) → (many) enrollments

Important Note About Deletion (FK Errors)

If you try to delete a course that is still referenced by
modules / enrollments / announcements, PostgreSQL will throw a foreign key error
(SQLState 23503).

Possible solutions:

Recommended (production approach):
Use onDelete="CASCADE" on foreign keys if the business logic allows automatic deletion of child records.

Academic approach:
Do not allow deletion of a “parent” entity while child entities exist.
This is safer and prevents accidental data loss.

Practical demo approach:
First delete child records, then delete the course. (FIXED)

6) Security (JWT + Roles)

The project uses JWT-based authentication.

Roles

ADMIN

TEACHER

STUDENT

Access Examples

POST / PUT / DELETE for courses and modules — ADMIN or TEACHER

GET requests — any authenticated user (isAuthenticated())

Common 403 Forbidden Causes

Missing Authorization: Bearer <token> header

Expired token

Insufficient role (e.g., STUDENT tries to delete a course)

Request is redirected to /error without proper access (visible in security logs)

7) Liquibase (Migrations and Seeds)

Main file:

db/changelog/db.changelog-master.xml


It includes:

Table creation changesets 001–013

Seed data (roles, users, courses, etc.) 014–027

Fixes (e.g., default timestamps)

Rule:
Never modify old changesets — always add new ones.

8) Run Instructions (For the Instructor)
   8.1. PostgreSQL

Create the database:

create database journal;

8.2. application.properties

Example:

spring:
datasource:
url: jdbc:postgresql://localhost:5432/journal
username: postgres
password: your_password

8.3. Start the Application
Run the JournalApplication class.

After startup:

Liquibase applies migrations

Test data (seed) is inserted

API is available at: http://localhost:8080

9) Postman Collection (How to Submit for Review)

The repository contains a Postman collection, for example:

postman/JournalAPI.postman_collection.json


The collection includes:

Authentication (token generation)

CRUD requests for all entities

Example JSON request bodies

Authorization: Bearer {{token}} header

How to Use

Postman → Import → select the collection

Set variable baseUrl = http://localhost:8080

Run Auth request and save the token

Execute other requests

10) Exam Demo Scenario

Follow a strict step-by-step demo script:

Start the application → show Liquibase executed successfully

Postman Auth → obtain JWT token

GET /courses → show course list

POST /modules (with courseId) → create a module

POST /lessons → create a lesson

POST /assignments → create an assignment

POST /submissions (as student) → submit work

POST /grades (as teacher) → grade submission

Show relationships in the database (pgAdmin SELECT / JOIN)

Demonstrate why DELETE may fail due to FK constraints and explain CASCADE vs restrictions

11) Common Issues (And How to Explain Them)
    Foreign Key Error During Seed/Insert

Cause:
A child record is inserted without an existing parent
(e.g., submission.assignment_id = 1 but assignment with ID 1 does not exist).

Solution:

Correct seed migration order

Avoid hardcoded IDs and ensure proper data dependency chain

403 Forbidden

Cause:
Role mismatch, missing/expired token, or @PreAuthorize restriction.

Solution:
Authenticate as ADMIN or TEACHER and send a valid Authorization header.