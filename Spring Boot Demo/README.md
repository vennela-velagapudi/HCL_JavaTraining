# HCL Spring Boot Product REST API

A beginner-friendly Spring Boot REST API using an in-memory `ArrayList<Product>`.

## Requirements

- JDK 17 or later
- Maven (or use the Maven wrapper if you add one)

## Run in IntelliJ IDEA

1. Extract this project.
2. Open the `hcl-spring-demo` folder in IntelliJ IDEA.
3. Set the Project SDK to Java 17 or later.
4. Wait for Maven dependencies to load.
5. Run `SpringDemoApplication.java`.
6. Open `http://localhost:8080/` in a browser.

## API endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/` | Welcome message |
| GET | `/welcome` | Welcome message |
| POST | `/products` | Add a product |
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get one product |
| PUT | `/products/{id}` | Update a product |
| DELETE | `/products/{id}` | Delete a product |

### Add a product

Send a POST request to `http://localhost:8080/products` with JSON:

```json
{
  "id": 1,
  "name": "Laptop",
  "price": 55000.0,
  "quantity": 4
}
```

### Get all products

Send a GET request to `http://localhost:8080/products`.

### Get one product

Send a GET request to `http://localhost:8080/products/1`.

### Update a product

Send a PUT request to `http://localhost:8080/products/1` with JSON:

```json
{
  "id": 1,
  "name": "Updated Laptop",
  "price": 60000.0,
  "quantity": 5
}
```

### Delete a product

Send a DELETE request to `http://localhost:8080/products/1`.

## Important note

This practice project stores products in an in-memory `ArrayList`. It does not use a database, so all products disappear when the application stops or restarts. This matches the simple storage approach in the supplied class example.

## Push to GitHub

Create an empty GitHub repository first. Then open a terminal in this project folder and run:

```bash
git init
git add .
git commit -m "Add Spring Boot product REST API"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your actual GitHub repository URL.
