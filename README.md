# Student 6 - FSD-II Practical Exam

## Program 1 (E06): Servlet Login with Predefined User Credentials

Folder: `Student6_P1`

Create a login form and a LoginServlet that validates three predefined users: admin/admin123, student/student123 and faculty/faculty123. For valid credentials, display a personalised welcome message; for invalid credentials, display a clear error and provide a link to try again. Do not display the password in the response. Keep the validation logic separate so it can later be replaced with database authentication.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H07): Employee Directory Web Application Using Servlet and JDBC

Folder: `Student6_P2`

Create a web-based Employee Directory using JSP, Servlet, JDBC and MySQL. Implement add employee, view all employees, search by employee ID, update employee details and delete an employee. Use a model class and DAO for database operations, PreparedStatement for SQL, and JSP pages for forms and tabular output. Validate salary and required fields, handle duplicate IDs and missing records, and display operation-specific success/error messages. Keep JDBC code out of JSP pages.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
