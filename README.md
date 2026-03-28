# E-Commerce Order Management System with Automated Testing

## Project Description

This project is a web-based **E-Commerce Order Management System** developed using **Java and Spring Boot**. The application allows users to browse products, add them to the cart, place orders, and track order history. An admin can manage products and view all customer orders.

Along with development, the project also includes **manual testing, API testing, and automation testing** to ensure the application works correctly.

---

## Technologies Used

* Java 17
* Spring Boot 3.1.5
* MySQL 8.0
* HTML / CSS / JavaScript
* REST APIs
* JUnit 5 (Unit Testing)
* Mockito (Mocking Framework)
* Selenium WebDriver 4.15 (Automation Testing)
* TestNG (Test Framework)
* Postman (API Testing)
* Maven (Build Tool)
* Git (Version Control)

---

## System Modules

### User Module
* Register new account
* Login to system
* Browse available products
* Add products to cart
* Place order
* View order history

### Admin Module
* Add new products
* Update product details
* Delete products
* View all orders
* Manage product inventory

---

## Project Structure

```
ecommerce/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── EcommerceApplication.java
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── controller/
│   │   │   └── config/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/ (CSS, JS)
│   │       └── templates/ (HTML)
│   └── test/
│       └── java/com/ecommerce/
│           ├── service/
│           └── selenium/
├── test-cases/
├── postman/
├── pom.xml
├── .gitignore
└── README.md
```

---

## Prerequisites

Before running this application, ensure you have:

* Java 17 or higher installed
* MySQL 8.0 or higher installed
* Maven 3.6+ installed
* IDE (IntelliJ IDEA / Eclipse / VS Code)
* Postman (for API testing)
* Chrome Browser (for Selenium tests)

---

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd ecommerce
```

### 2. Configure Database
* Open MySQL and create a database (or let Spring Boot auto-create it)
* Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build the Project
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

---

## API Endpoints

### User APIs
* `POST /api/users/register` - Register new user
* `POST /api/users/login` - User login

### Product APIs
* `GET /api/products` - Get all products
* `GET /api/products/{id}` - Get product by ID
* `POST /api/products` - Add new product (Admin)
* `PUT /api/products/{id}` - Update product (Admin)
* `DELETE /api/products/{id}` - Delete product (Admin)

### Cart APIs
* `POST /api/cart/add` - Add product to cart
* `GET /api/cart/{userId}` - Get user's cart
* `DELETE /api/cart/{id}` - Remove item from cart

### Order APIs
* `POST /api/orders/place` - Place order
* `GET /api/orders/{userId}` - Get user's order history
* `GET /api/orders/all` - Get all orders (Admin)

---

## Testing

### Run Unit Tests
```bash
mvn test
```

### Run Selenium Tests
```bash
mvn test -Dtest=LoginTest
```

### Manual Testing
Refer to `test-cases/manual-test-cases.xlsx` for detailed test scenarios

### API Testing
Import `postman/ecommerce-api-collection.json` into Postman

---

## Key Features

* Secure login and registration system
* Product catalog management
* Shopping cart functionality
* Order tracking system
* RESTful API architecture
* Comprehensive unit testing
* Automated UI testing with Selenium
* Manual test case documentation

---

## Project Outcome

The project demonstrates the integration of **Java development and software testing practices**. It showcases skills in:
* Backend development with Spring Boot
* Database design and management
* RESTful API development
* Manual testing
* API testing with Postman
* Unit testing with JUnit and Mockito
* Automation testing with Selenium

This project helps in understanding the **complete software development lifecycle (SDLC)** from requirement analysis to testing and deployment.

---

## Future Enhancements

* Payment gateway integration (Stripe/PayPal)
* Email notification system
* Advanced search and filtering
* Performance testing using JMeter
* Docker containerization
* CI/CD pipeline setup

---

## Author

**Your Name**  
Java Developer & Software Tester

---

## License

This project is for educational and portfolio purposes.
