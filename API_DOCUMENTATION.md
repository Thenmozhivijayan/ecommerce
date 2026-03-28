# REST API Documentation

## Base URL
```
http://localhost:8080/api
```

---

## User APIs

### 1. Register User
**Endpoint:** `POST /api/users/register`

**Request Body:**
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "role": "USER",
  "createdAt": "2024-01-15T10:30:00"
}
```

---

### 2. Login User
**Endpoint:** `POST /api/users/login`

**Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "role": "USER"
}
```

---

### 3. Get User by ID
**Endpoint:** `GET /api/users/{id}`

**Response:** `200 OK`

---

### 4. Get All Users
**Endpoint:** `GET /api/users`

**Response:** `200 OK` (Array of users)

---

### 5. Delete User
**Endpoint:** `DELETE /api/users/{id}`

**Response:** `200 OK`

---

## Product APIs

### 1. Get All Products
**Endpoint:** `GET /api/products`

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 899.99,
    "stock": 50,
    "category": "Electronics",
    "imageUrl": null
  }
]
```

---

### 2. Get Product by ID
**Endpoint:** `GET /api/products/{id}`

**Response:** `200 OK`

---

### 3. Get Products by Category
**Endpoint:** `GET /api/products/category/{category}`

**Example:** `GET /api/products/category/Electronics`

**Response:** `200 OK`

---

### 4. Search Products
**Endpoint:** `GET /api/products/search?keyword={keyword}`

**Example:** `GET /api/products/search?keyword=laptop`

**Response:** `200 OK`

---

### 5. Add Product (Admin)
**Endpoint:** `POST /api/products`

**Request Body:**
```json
{
  "name": "Tablet",
  "description": "10-inch tablet",
  "price": 299.99,
  "stock": 100,
  "category": "Electronics"
}
```

**Response:** `201 Created`

---

### 6. Update Product (Admin)
**Endpoint:** `PUT /api/products/{id}`

**Request Body:**
```json
{
  "name": "Updated Laptop",
  "description": "Updated description",
  "price": 799.99,
  "stock": 45,
  "category": "Electronics"
}
```

**Response:** `200 OK`

---

### 7. Delete Product (Admin)
**Endpoint:** `DELETE /api/products/{id}`

**Response:** `200 OK`

---

## Cart APIs

### 1. Add to Cart
**Endpoint:** `POST /api/cart/add`

**Request Body:**
```json
{
  "userId": 1,
  "productId": 2,
  "quantity": 2
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "user": { "id": 1, "username": "john_doe" },
  "product": { "id": 2, "name": "Smartphone", "price": 699.99 },
  "quantity": 2,
  "addedAt": "2024-01-15T11:00:00"
}
```

---

### 2. Get User's Cart
**Endpoint:** `GET /api/cart/{userId}`

**Response:** `200 OK` (Array of cart items)

---

### 3. Get Cart Total
**Endpoint:** `GET /api/cart/{userId}/total`

**Response:** `200 OK`
```json
{
  "total": 1399.98
}
```

---

### 4. Remove Item from Cart
**Endpoint:** `DELETE /api/cart/{cartId}`

**Response:** `200 OK`

---

### 5. Clear Cart
**Endpoint:** `DELETE /api/cart/clear/{userId}`

**Response:** `200 OK`

---

## Order APIs

### 1. Place Order
**Endpoint:** `POST /api/orders/place`

**Request Body:**
```json
{
  "userId": 1
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "user": { "id": 1, "username": "john_doe" },
  "orderDate": "2024-01-15T12:00:00",
  "totalAmount": 1399.98,
  "status": "PENDING",
  "orderItems": [
    {
      "id": 1,
      "product": { "id": 2, "name": "Smartphone" },
      "quantity": 2,
      "price": 699.99
    }
  ]
}
```

---

### 2. Get User's Orders
**Endpoint:** `GET /api/orders/{userId}`

**Response:** `200 OK` (Array of orders, sorted by date desc)

---

### 3. Get All Orders (Admin)
**Endpoint:** `GET /api/orders/all`

**Response:** `200 OK` (Array of all orders)

---

### 4. Get Order Details
**Endpoint:** `GET /api/orders/detail/{orderId}`

**Response:** `200 OK`

---

### 5. Update Order Status (Admin)
**Endpoint:** `PUT /api/orders/{orderId}/status`

**Request Body:**
```json
{
  "status": "CONFIRMED"
}
```

**Valid Status Values:**
- PENDING
- CONFIRMED
- SHIPPED
- DELIVERED
- CANCELLED

**Response:** `200 OK`

---

## Error Responses

### 400 Bad Request
```json
{
  "error": "Error message describing the issue"
}
```

### 401 Unauthorized
```json
{
  "error": "Invalid username or password"
}
```

### 404 Not Found
```json
{
  "error": "Resource not found"
}
```

---

## Testing with Postman

1. Import the API collection from `postman/ecommerce-api-collection.json`
2. Set base URL: `http://localhost:8080/api`
3. Test each endpoint with sample data
4. Verify response status codes and data

---

## Notes

- All endpoints support CORS (Cross-Origin Resource Sharing)
- User authentication is basic (username/password)
- Admin endpoints should be protected (future enhancement)
- Passwords are stored in plain text (use encryption in production)
