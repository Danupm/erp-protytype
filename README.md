ERP Spring Boot sample project
=============================

Structure:
- src/main/java/com.example.erp/model (entities)
- src/main/java/com.example.erp/repo (Spring Data JPA repos)
- src/main/java/com.example.erp/service (business logic)
- src/main/java/com.example.erp/controller (REST controllers)
- src/main/resources/application.properties

Run:
- Build with: mvn clean package
- Run: mvn spring-boot:run
- H2 console: http://localhost:8080/h2-console
- APIs: see PDF or code for endpoints under /api/*

Notes:
- No authentication (as requested).
- Uses H2 in-memory DB by default. Change spring.datasource.url to use MySQL.
- Invoice scheduler is enabled; it marks invoices older than 30 days as OVERDUE.
