# SkillLab: Training Institute Course and Batch Management System

A full-stack web application designed to streamline the operational lifecycle of classroom training batches. This system replaces scattered spreadsheets with a centralized portal for managing courses, trainers, students, batches, and enrolments.

## 🚀 Features
*   **Dashboard Analytics:** Real-time counts of active courses, batches, and total enrolments.
*   **Master Data Management:** Full CRUD (Create, Read, Update, Delete) operations for Courses, Trainers, and Students.
*   **Batch Scheduling:** Assign courses and trainers to specific batches with defined capacities.
*   **Capacity-Aware Enrolment (Business Logic):** The system automatically validates batch capacity. If a batch is full, the backend safely rejects the enrolment and displays a red error message on the frontend.
*   **Soft Delete:** Records are not permanently deleted if they have dependent enrolments. Instead, their status is toggled to `active=false` to preserve data integrity.

## 🛠️ Technology Stack
*   **Frontend:** Angular (v17+), TypeScript, Bootstrap 5, HTML/CSS
*   **Backend:** Spring Boot (v4.2.0), Java (v17), Spring Data JPA, Hibernate
*   **Database:** MySQL (v8.0)
*   **Testing Tools:** Postman, MySQL Workbench

## 💻 Setup Instructions (How to Run)

### 1. Database Setup
1. Open MySQL Workbench.
2. Create a new schema named: `skilllab_db`.
3. *(Note: Spring Boot will automatically generate the tables via Hibernate `ddl-auto=update`).*

### 2. Backend Setup (Spring Boot)
1. Open the `backend` folder in IntelliJ IDEA (or Eclipse).
2. Navigate to `src/main/resources/application.properties`.
3. Update the database credentials to match your local MySQL setup:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/skilllab_db
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD



---

### One Final Reminder!
Make sure that the `application.properties` file you uploaded to GitHub actually has the password removed. It should look like this:
`spring.datasource.password=YOUR_PASSWORD`

If you accidentally uploaded your real password (`Praveen@23`), click on the `application.properties` file in GitHub, click the pencil icon (✏️), erase the password, and commit the change. 

You are completely done! 🎉
