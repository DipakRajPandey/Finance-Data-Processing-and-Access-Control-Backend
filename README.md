README Clarity
Start with a project overview: purpose, key features, tech stack (Spring Boot, MySQL, Spring Security, etc.).
Include a visual diagram if possible (ER diagram or flowchart of main modules).
Use headings, bullet points, and code blocks for readability.
Setup Process
Prerequisites: Java 17+, Maven, MySQL.

Clone repository:

git clone <repo_url>
Configure database: create schema Finance or let spring.jpa.hibernate.ddl-auto=update create tables automatically.

Update application.properties:

spring.datasource.username=root
spring.datasource.password=
server.port=9090
spring.security.user.name=dipak
spring.security.user.password=dipak

Run the application:

mvn spring-boot:run
Optional: Seed data if needed.
API Explanation
List all endpoints with:
URL, HTTP method, request body, and response body.
Authentication requirements.
Example request/response.

Example:

Endpoint	Method	Auth	Request Body	Response
/user/add	POST	
Basic	{ "name": "John", "email": "...@gmail.com", "password": "..." }	
/dashboard/records	GET	Basic	None
{ "totalIncome": 10000, "totalExpense": 5000, "netBalance": 5000, "categoryTotals": [...], "monthlyTrends": [...] }

Assumptions Made

amount field in FinancialRecords is numeric.
category is String, not enum.
All users have roles: USER or ADMIN.
Dashboard shows monthly trends based on year/month of date column.
Trade-offs Considered
Used manual DTO mapping instead of SELECT new DTO(...) to avoid type casting errors.
BCryptPasswordEncoder for password hashing without Spring Security’s full user management.
Category totals computed using Object[] raw query instead of complex JPQL constructor expressions for simplicity.
Basic authentication used instead of JWT for simplicity in demo/testing.
