# Student Management System
Java 17, Spring Boot 3.3, Thymeleaf, Bootstrap 5, Spring Data JPA, MySQL 8.

## Requirements
JDK 17 or 21, Maven 3.8+, MySQL 8, internet (Maven downloads and CDN styles/charts).

## Setup
1. Extract the ZIP and open the `student-management-system` folder in VS Code or IntelliJ.
2. Start MySQL. Optionally run `mysql -u root -p < database.sql` (the app also creates the database if the user is allowed to).
3. Set your MySQL login in `src/main/resources/application.properties`, or set environment variables:
   - PowerShell: `$env:DB_USERNAME="root"; $env:DB_PASSWORD="yourpassword"`
   - Linux/macOS: `export DB_USERNAME=root DB_PASSWORD=yourpassword`
4. Run `mvn spring-boot:run`
5. Open http://localhost:8080 and log in with **admin / admin123** (change in application.properties).

Tables are created by Hibernate. Sample students, subjects and marks are added when both tables are empty.

## Test checklist
| Feature | Steps | Expected |
|---|---|---|
| Login | Try a wrong password, then admin123 | Error, then dashboard |
| Add | Add student, fill all fields | Listed with "Student saved" |
| Validation | Reuse roll number STU001 | Form shows an error |
| Search | Search "diya" or "STU003" | Matching row only |
| Profile / Edit | View, then Edit and save | Changes shown |
| Delete | Delete a student and confirm | Row removed, marks removed |
| Subjects | Add, edit, delete a subject | Table updates |
| Marks | Open profile, save marks twice for one subject | Updated, totals and GPA recalculate |
| Dashboard | Open Dashboard | Counts, two charts, recent list |
| Logout | Log out, then open /students | Login page |

## GPA
Marks are out of 100. Grade points: 90+ = 10, 80+ = 9, 70+ = 8, 60+ = 7, 50+ = 6, 40+ = 5, below 40 = 0.
GPA = sum(points x credits) / sum(credits). Check your college's scheme and adjust `Mark.gradePoint()`.

## Troubleshooting
- `Access denied`: wrong MySQL username or password.
- `Communications link failure`: MySQL is not running.
- Port in use: change `server.port`.
