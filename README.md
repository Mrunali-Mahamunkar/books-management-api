Books Management REST API

A simple Spring Boot RESTful API for managing books with full CRUD, search (by book name and author), and sorting by price.

Features

Create, Read, Update, Delete books (title, author(s), category, price, publish date, ISBN, editions).
Search by book name and author name using Spring Data JPA Specifications.
Sort results by price (ascending/descending).
Layered architecture: Controller → Service → Repository.

Tech Stack

Java, Spring Boot
Spring Data JPA
MySQL
Postman (testing)

Getting Started

Prerequisites

Java 
Maven or Gradle
MySQL database
Git

Configuration

Create a MySQL database (for example booksdb).

Add DB settings to src/main/resources/application.properties (or application.yml):

spring.datasource.url=jdbc:mysql://localhost:3306/booksdb?useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Replace YOUR_DB_USER and YOUR_DB_PASSWORD with your credentials.

Run the Application

Using Maven:
mvn spring-boot:run

Or build & run jar:
mvn clean package
java -jar target/your-artifact-name.jar

API Endpoints (examples)

POST /api/v2/books — Create a book

GET /api/v2/get-all-books — Get all books

GET /api/v2/get-book/{bookId} — Get book by id

PUT /api/v2/update-book/{bookId} — Update book

DELETE /api/v2/delete-book/{bookId} — Delete book

POST /api/v2/books/{bookId}/authors/{authorId} — Assign author to book

POST /api/v2/editions/{bookId} — Add edition to book

GET /api/v2/books/search?name={name}&authorName={author}&direction={asc|desc} — Search by book & author and sort by price

Example Request JSON (Create Book)

{
  "bookName": "Spring in Action",
  "price": 350.0,
  "publishDate": "2022-05-01",
  "isbn": { "isbnNum": "9781234567897" },
  "authors": [],
  "edition": []
}

Testing

Use Postman to validate endpoints. Create collections for CRUD and search requests.

Notes & Tips

Ensure entity bidirectional lists are initialized to avoid NullPointerException when adding relations.
Use JpaSpecificationExecutor on BookRepository for search by specifications.
Use proper validation annotations (@NotNull, @DecimalMin, @DecimalMax, @Past) and a global exception handler for production readiness.