# Student Management System (AJP Course Project)

Technologies: JDBC, Java Servlet, HttpSession, JSP (+JSTL), Spring Core (IoC/DI), Spring MVC, MySQL.

## Requirements
- JDK 11 or 17
- Apache Tomcat **9** (not 10/11: they use `jakarta.*`, this project uses `javax.*`)
- MySQL 8
- Maven (or an IDE with Maven support: Eclipse / IntelliJ / NetBeans)

## Setup
1. Run `sql/schema.sql` in MySQL (creates `sms_db`, both tables, and the default admin).
2. Open `src/main/webapp/WEB-INF/applicationContext.xml` and set your MySQL `username` and `password`.
3. Build: `mvn clean package` -> copy `target/student-management-system.war` into Tomcat's `webapps/` and start Tomcat.
   (Or import as a Maven project in your IDE and "Run on Server" with Tomcat 9.)
4. Open: http://localhost:8080/student-management-system/

## Default admin
- Username: `admin`   Password: `admin123`

## Quick test checklist (take screenshots as you go)
1. Register a student -> redirected to login with success message.
2. Login as student -> student dashboard -> My Profile -> update mobile/address.
3. While logged in as student, open `/admin/dashboard` -> 403 Access denied.
4. Logout, then open `/student/profile` directly -> redirected to login.
5. Login as admin -> view list, view one, add, edit, delete a student.
6. Check the `student` table in MySQL: `password_hash` is a 64-character hash, not the password.
