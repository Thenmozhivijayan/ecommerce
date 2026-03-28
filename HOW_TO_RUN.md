# HOW TO RUN - E-Commerce Order Management System
# =====================================================
# Follow every step in ORDER. Do NOT skip any step.
# =====================================================


## STEP 1 — CHECK REQUIREMENTS
# Before starting, make sure these are installed on your PC:
#
#   Java 17+     → check with:  java -version
#   Maven 3.6+   → check with:  mvn -version
#   MySQL 8.0+   → check with:  mysql --version
#   Chrome       → needed only for Selenium tests
#
# If any is missing, install it first before continuing.


## STEP 2 — SETUP MYSQL DATABASE
# Open MySQL command line or MySQL Workbench and run:

```sql
CREATE DATABASE IF NOT EXISTS ecommerce_db;
```

# That's it. Spring Boot will auto-create all tables on first run.
# Default DB credentials used in this project:
#   username = root
#   password = root
#
# If YOUR MySQL password is different, update this file:
#   src/main/resources/application.properties
#
#   Change these two lines:
#     spring.datasource.username=root      ← your MySQL username
#     spring.datasource.password=root      ← your MySQL password


## STEP 3 — OPEN TERMINAL / CMD
# Open Command Prompt or Terminal and navigate to the project folder:

```bash
cd C:\Users\Thenm\Documents\ecommerce
```


## STEP 4 — BUILD THE PROJECT
# This downloads all dependencies and compiles the code:

```bash
mvn clean install -DskipTests
```

# Wait for: BUILD SUCCESS
# If you see errors, check that Java and Maven are installed correctly.


## STEP 5 — RUN THE APPLICATION

```bash
mvn spring-boot:run
```

# Wait for this message in the console:
#   Started EcommerceApplication on port 8080
#
# The app is now running at → http://localhost:8080


## STEP 6 — OPEN IN BROWSER
# Open Chrome or any browser and go to:

```
http://localhost:8080
```

# You will see the Login page.
#
# Use these default accounts to login:
#
#   ADMIN account:
#     Username : admin
#     Password : admin123
#
#   USER account:
#     Username : john_doe
#     Password : user123


## STEP 7 — STOP THE APPLICATION
# To stop the app, go back to the terminal and press:

```
Ctrl + C
```


---


## OPTIONAL — RUN UNIT TESTS (JUnit)
# Make sure the app is NOT running, then:

```bash
mvn test -Dtest=ProductServiceTest,OrderServiceTest,UserServiceTest
```

# Results will show PASSED or FAILED for each test.


## OPTIONAL — RUN SELENIUM TESTS (Automation)
# Requirements:
#   - App MUST be running (do Step 5 first in a separate terminal)
#   - Chrome browser must be installed
#
# Then in another terminal run:

```bash
# Run Login automation test
mvn test -Dtest=LoginTest

# Run Product automation test
mvn test -Dtest=ProductTest

# Run Order automation test
mvn test -Dtest=OrderTest
```


## OPTIONAL — TEST APIs WITH POSTMAN
# 1. Open Postman
# 2. Click Import
# 3. Select this file:  postman/ecommerce-api-collection.json
# 4. Make sure the app is running (Step 5)
# 5. Send requests — base URL is http://localhost:8080


---


## QUICK REFERENCE — ALL PAGES

| Page          | URL                              |
|---------------|----------------------------------|
| Home/Login    | http://localhost:8080            |
| Register      | http://localhost:8080/register.html |
| Products      | http://localhost:8080/index.html |
| Cart          | http://localhost:8080/cart.html  |
| Orders        | http://localhost:8080/orders.html |
| Admin Panel   | http://localhost:8080/admin.html |


## QUICK REFERENCE — KEY API ENDPOINTS

| Action              | Method | URL                          |
|---------------------|--------|------------------------------|
| Register user       | POST   | /api/users/register          |
| Login               | POST   | /api/users/login             |
| Get all products    | GET    | /api/products                |
| Add to cart         | POST   | /api/cart/add                |
| Place order         | POST   | /api/orders/place            |
| View order history  | GET    | /api/orders/{userId}         |
| View all orders     | GET    | /api/orders/all              |


---


## COMMON ERRORS & FIXES

# ERROR: "Access denied for user 'root'@'localhost'"
#   FIX: Wrong MySQL password. Update application.properties (see Step 2)

# ERROR: "Port 8080 already in use"
#   FIX: Another app is using port 8080. Stop it, or change port in:
#        application.properties → server.port=8081

# ERROR: "java: command not found"
#   FIX: Java is not installed or not added to PATH. Install Java 17.

# ERROR: "mvn: command not found"
#   FIX: Maven is not installed or not added to PATH. Install Maven 3.6+.

# ERROR: "Communications link failure" (MySQL)
#   FIX: MySQL service is not running. Start it:
#        Windows → Open Services → Start MySQL80
