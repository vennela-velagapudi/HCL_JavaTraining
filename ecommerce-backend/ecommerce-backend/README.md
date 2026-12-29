# ecommerce-backend

Spring Boot JPA CRUD backend matching the FakeStore product schema (`id`, `title`, `price`, `description`, `category`, `image`, `rating.{rate, count}`).

## Run Setup
1. Ensure MySQL is running locally.
2. Set `DB_PASSWORD` in your environment (never commit passwords to Git):
   - **IntelliJ:** Run Configuration -> Environment variables -> `DB_PASSWORD=your_password`
   - **PowerShell:**
     ```powershell
     $env:DB_PASSWORD="your_password"
     mvn spring-boot:run
     ```
3. Seed FakeStore records (in a second PowerShell window):
   ```powershell
   .\seed-products.ps1
   ```
4. Test endpoints:
   - `GET http://localhost:8080/products`
   - `GET http://localhost:8080/products/1`
   - `GET http://localhost:8080/products?category=men's clothing`
