# Database Design Documentation

## Database Name: ecommerce_db

---

## Tables Overview

### 1. users
Stores user account information for both customers and admins.

| Column     | Type         | Constraints                  | Description                    |
|------------|--------------|------------------------------|--------------------------------|
| id         | BIGINT       | PRIMARY KEY, AUTO_INCREMENT  | Unique user identifier         |
| username   | VARCHAR(50)  | NOT NULL, UNIQUE             | User's login username          |
| email      | VARCHAR(100) | NOT NULL, UNIQUE             | User's email address           |
| password   | VARCHAR(255) | NOT NULL                     | Encrypted password             |
| role       | VARCHAR(20)  | NOT NULL, DEFAULT 'USER'     | USER or ADMIN                  |
| created_at | TIMESTAMP    | DEFAULT CURRENT_TIMESTAMP    | Account creation date          |

---

### 2. products
Stores product catalog information.

| Column      | Type         | Constraints                  | Description                    |
|-------------|--------------|------------------------------|--------------------------------|
| id          | BIGINT       | PRIMARY KEY, AUTO_INCREMENT  | Unique product identifier      |
| name        | VARCHAR(100) | NOT NULL                     | Product name                   |
| description | VARCHAR(500) | NULL                         | Product description            |
| price       | DOUBLE       | NOT NULL                     | Product price                  |
| stock       | INT          | NOT NULL                     | Available quantity             |
| category    | VARCHAR(50)  | NULL                         | Product category               |
| image_url   | VARCHAR(255) | NULL                         | Product image URL              |
| created_at  | TIMESTAMP    | DEFAULT CURRENT_TIMESTAMP    | Product added date             |

---

### 3. cart
Stores items added to user's shopping cart.

| Column     | Type      | Constraints                  | Description                    |
|------------|-----------|------------------------------|--------------------------------|
| id         | BIGINT    | PRIMARY KEY, AUTO_INCREMENT  | Unique cart item identifier    |
| user_id    | BIGINT    | FOREIGN KEY, NOT NULL        | References users(id)           |
| product_id | BIGINT    | FOREIGN KEY, NOT NULL        | References products(id)        |
| quantity   | INT       | NOT NULL                     | Quantity of product            |
| added_at   | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP    | Date added to cart             |

---

### 4. orders
Stores order header information.

| Column       | Type         | Constraints                  | Description                    |
|--------------|--------------|------------------------------|--------------------------------|
| id           | BIGINT       | PRIMARY KEY, AUTO_INCREMENT  | Unique order identifier        |
| user_id      | BIGINT       | FOREIGN KEY, NOT NULL        | References users(id)           |
| order_date   | TIMESTAMP    | DEFAULT CURRENT_TIMESTAMP    | Order placement date           |
| total_amount | DOUBLE       | NOT NULL                     | Total order amount             |
| status       | VARCHAR(20)  | NOT NULL, DEFAULT 'PENDING'  | Order status                   |

**Status Values:** PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED

---

### 5. order_items
Stores individual items within each order.

| Column     | Type   | Constraints                  | Description                    |
|------------|--------|------------------------------|--------------------------------|
| id         | BIGINT | PRIMARY KEY, AUTO_INCREMENT  | Unique order item identifier   |
| order_id   | BIGINT | FOREIGN KEY, NOT NULL        | References orders(id)          |
| product_id | BIGINT | FOREIGN KEY, NOT NULL        | References products(id)        |
| quantity   | INT    | NOT NULL                     | Quantity ordered               |
| price      | DOUBLE | NOT NULL                     | Price at time of order         |

---

## Entity Relationships

```
users (1) ----< (M) cart
users (1) ----< (M) orders
products (1) ----< (M) cart
products (1) ----< (M) order_items
orders (1) ----< (M) order_items
```

---

## Database Configuration

**Connection URL:** `jdbc:mysql://localhost:3306/ecommerce_db`

**Default Credentials:**
- Username: root
- Password: root

**JPA Configuration:**
- DDL Auto: update (auto-creates/updates tables)
- Show SQL: true (logs SQL queries)
- Dialect: MySQL

---

## Sample Data

The application automatically loads sample data on first run:

**Users:**
- Admin: username=admin, password=admin123
- User: username=john_doe, password=user123

**Products:**
- 8 sample products across categories: Electronics, Clothing, Footwear, Accessories

---

## Notes

- All foreign keys have CASCADE DELETE for data integrity
- Passwords should be encrypted in production (BCrypt recommended)
- Timestamps are automatically set using @PrePersist
- JPA will auto-generate tables based on entity classes
