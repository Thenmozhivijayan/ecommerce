# Backend Architecture Documentation

## Three-Tier Architecture

```
┌─────────────────────────────────────┐
│     Controller Layer (REST API)     │
│  - UserController                   │
│  - ProductController                │
│  - CartController                   │
│  - OrderController                  │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│     Service Layer (Business Logic)  │
│  - UserService                      │
│  - ProductService                   │
│  - CartService                      │
│  - OrderService                     │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│   Repository Layer (Data Access)    │
│  - UserRepository                   │
│  - ProductRepository                │
│  - CartRepository                   │
│  - OrderRepository                  │
│  - OrderItemRepository              │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│         Database (MySQL)            │
│  - users, products, cart,           │
│    orders, order_items              │
└─────────────────────────────────────┘
```

---

## Layer Responsibilities

### 1. Controller Layer
- Handles HTTP requests and responses
- Maps URLs to methods
- Validates input data
- Returns appropriate HTTP status codes
- Handles exceptions and error responses

### 2. Service Layer
- Contains business logic
- Performs data validation
- Manages transactions
- Coordinates between multiple repositories
- Implements complex operations

### 3. Repository Layer
- Direct database access
- CRUD operations
- Custom query methods
- Extends JpaRepository for automatic implementation

---

## Components Created

### Repositories (5 files)
1. **UserRepository** - User data access
2. **ProductRepository** - Product data access with search
3. **CartRepository** - Cart operations
4. **OrderRepository** - Order data access
5. **OrderItemRepository** - Order items data access

### Services (4 files)
1. **UserService** - User registration, login, management
2. **ProductService** - Product CRUD, search, stock management
3. **CartService** - Add/remove items, calculate total
4. **OrderService** - Place order, order history, status updates

### Controllers (4 files)
1. **UserController** - 5 endpoints (register, login, get, list, delete)
2. **ProductController** - 7 endpoints (CRUD, search, category filter)
3. **CartController** - 5 endpoints (add, get, total, remove, clear)
4. **OrderController** - 5 endpoints (place, history, all, detail, status)

---

## Total API Endpoints: 22

### User APIs (5)
- POST /api/users/register
- POST /api/users/login
- GET /api/users/{id}
- GET /api/users
- DELETE /api/users/{id}

### Product APIs (7)
- GET /api/products
- GET /api/products/{id}
- GET /api/products/category/{category}
- GET /api/products/search?keyword=
- POST /api/products
- PUT /api/products/{id}
- DELETE /api/products/{id}

### Cart APIs (5)
- POST /api/cart/add
- GET /api/cart/{userId}
- GET /api/cart/{userId}/total
- DELETE /api/cart/{cartId}
- DELETE /api/cart/clear/{userId}

### Order APIs (5)
- POST /api/orders/place
- GET /api/orders/{userId}
- GET /api/orders/all
- GET /api/orders/detail/{orderId}
- PUT /api/orders/{orderId}/status

---

## Key Features Implemented

✅ RESTful API design
✅ Dependency Injection
✅ Exception handling
✅ Transaction management (@Transactional)
✅ CORS enabled for frontend integration
✅ Proper HTTP status codes
✅ JSON request/response format
✅ Business logic validation
✅ Stock management
✅ Cart to order conversion
✅ Order history tracking

---

## Design Patterns Used

1. **Repository Pattern** - Data access abstraction
2. **Service Pattern** - Business logic separation
3. **Dependency Injection** - Loose coupling
4. **RESTful Architecture** - Standard API design
5. **DTO Pattern** - Data transfer (implicit in request/response)

---

## Testing Endpoints

Use Postman or any REST client to test:

1. Start application: `mvn spring-boot:run`
2. Base URL: `http://localhost:8080/api`
3. Test user registration
4. Test login
5. Test product listing
6. Test add to cart
7. Test place order

---

## Future Enhancements

- JWT authentication
- Password encryption (BCrypt)
- Role-based access control
- Input validation annotations
- Custom exception classes
- Pagination for list endpoints
- API versioning
- Request/Response DTOs
- Logging with SLF4J
