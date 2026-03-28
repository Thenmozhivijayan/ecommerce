# Quick Start Guide - Backend

## Prerequisites Check
- ✅ Java 17 installed
- ✅ MySQL 8.0 running
- ✅ Maven installed

---

## Step 1: Configure Database

Open MySQL and run:
```sql
CREATE DATABASE ecommerce_db;
```

Or let Spring Boot auto-create it (already configured in application.properties)

---

## Step 2: Update Database Credentials

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

---

## Step 3: Build the Project

```bash
mvn clean install
```

---

## Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run from IDE:
- Right-click on `EcommerceApplication.java`
- Select "Run"

---

## Step 5: Verify Application Started

Look for console output:
```
E-Commerce Application Started Successfully!
Sample users loaded!
Sample products loaded!
```

Application runs on: `http://localhost:8080`

---

## Step 6: Test APIs

### Test 1: Get All Products
```bash
curl http://localhost:8080/api/products
```

### Test 2: Register User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "test123",
    "role": "USER"
  }'
```

### Test 3: Login
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "user123"
  }'
```

### Test 4: Add to Cart
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 2,
    "productId": 1,
    "quantity": 1
  }'
```

### Test 5: Place Order
```bash
curl -X POST http://localhost:8080/api/orders/place \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 2
  }'
```

---

## Default Test Accounts

**Admin Account:**
- Username: `admin`
- Password: `admin123`
- Role: ADMIN

**User Account:**
- Username: `john_doe`
- Password: `user123`
- Role: USER

---

## Sample Products Available

1. Laptop - $899.99
2. Smartphone - $699.99
3. Headphones - $199.99
4. T-Shirt - $19.99
5. Jeans - $49.99
6. Running Shoes - $79.99
7. Backpack - $39.99
8. Watch - $149.99

---

## Common Issues & Solutions

### Issue 1: Port 8080 already in use
**Solution:** Change port in `application.properties`:
```properties
server.port=8081
```

### Issue 2: MySQL connection refused
**Solution:** 
- Verify MySQL is running
- Check username/password in application.properties
- Ensure database exists

### Issue 3: Build fails
**Solution:**
```bash
mvn clean
mvn install -U
```

---

## Project Structure Summary

```
src/main/java/com/ecommerce/
├── EcommerceApplication.java (Main class)
├── model/ (5 entities)
├── repository/ (5 repositories)
├── service/ (4 services)
├── controller/ (4 controllers)
└── config/ (DataLoader)
```

---

## Next Steps

1. ✅ Backend is ready
2. ⏭️ Create Frontend (HTML/CSS/JS)
3. ⏭️ Write Unit Tests (JUnit)
4. ⏭️ Create Selenium Tests
5. ⏭️ Document Test Cases
6. ⏭️ Create Postman Collection

---

## Useful Commands

**Stop application:** `Ctrl + C`

**Check logs:** Look at console output

**Rebuild:** `mvn clean install`

**Run tests:** `mvn test`

**Package as JAR:** `mvn package`

---

## API Documentation

Full API documentation available in: `API_DOCUMENTATION.md`

Total Endpoints: 22
- User APIs: 5
- Product APIs: 7
- Cart APIs: 5
- Order APIs: 5
