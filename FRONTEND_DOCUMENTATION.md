# Frontend Documentation

## Overview

The frontend is built using **HTML5, CSS3, and Vanilla JavaScript**. It provides a responsive and user-friendly interface for the e-commerce application.

---

## Pages Created (7 HTML Files)

### 1. **index.html** - Home Page / Product Listing
**URL:** `http://localhost:8080/index.html`

**Features:**
- Display all products in a grid layout
- Search products by keyword
- Filter products by category (Electronics, Clothing, Footwear, Accessories)
- Add products to cart
- Show cart item count in navigation
- Responsive product cards with hover effects

**Key Functions:**
- `loadProducts()` - Fetch and display all products
- `searchProducts()` - Search products by keyword
- `filterByCategory(category)` - Filter by category
- `addToCart(productId)` - Add product to cart
- `updateCartCount()` - Update cart badge

---

### 2. **login.html** - User Login
**URL:** `http://localhost:8080/login.html`

**Features:**
- User authentication form
- Username and password validation
- Store user session in localStorage
- Redirect to home (users) or admin panel (admins)
- Display test account credentials

**Key Functions:**
- `handleLogin(event)` - Process login request
- Stores: userId, username, userRole in localStorage

**Test Accounts:**
- Admin: username=admin, password=admin123
- User: username=john_doe, password=user123

---

### 3. **register.html** - User Registration
**URL:** `http://localhost:8080/register.html`

**Features:**
- New user registration form
- Email validation
- Password confirmation
- Username uniqueness check
- Auto-redirect to login after successful registration

**Key Functions:**
- `handleRegister(event)` - Process registration
- Password matching validation
- Email format validation

---

### 4. **cart.html** - Shopping Cart
**URL:** `http://localhost:8080/cart.html`

**Features:**
- Display all cart items in a table
- Show product name, price, quantity, subtotal
- Calculate and display cart total
- Remove individual items
- Clear entire cart
- Place order button
- Empty cart message

**Key Functions:**
- `loadCart()` - Fetch user's cart items
- `loadCartTotal()` - Calculate total amount
- `removeFromCart(cartId)` - Remove item
- `clearCart()` - Clear all items
- `placeOrder()` - Convert cart to order

**Access:** Login required

---

### 5. **orders.html** - Order History
**URL:** `http://localhost:8080/orders.html`

**Features:**
- Display all user orders
- Show order details (date, status, items, total)
- Color-coded order status badges
- Order items breakdown
- Sorted by date (newest first)

**Key Functions:**
- `loadOrders()` - Fetch user's order history
- `displayOrders(orders)` - Render orders
- `getStatusColor(status)` - Status badge colors

**Status Colors:**
- PENDING: Orange
- CONFIRMED: Blue
- SHIPPED: Purple
- DELIVERED: Green
- CANCELLED: Red

**Access:** Login required

---

### 6. **admin.html** - Admin Panel
**URL:** `http://localhost:8080/admin.html`

**Features:**
- Two tabs: Manage Products & View Orders
- Add new products with form
- View all products in table
- Delete products
- View all customer orders
- Update order status with dropdown
- Real-time status updates

**Key Functions:**
- `addProduct(event)` - Add new product
- `loadProducts()` - Display all products
- `deleteProduct(productId)` - Remove product
- `loadAllOrders()` - Fetch all orders
- `updateOrderStatus(orderId, status)` - Change order status

**Access:** Admin only (role check)

---

### 7. **style.css** - Stylesheet
**Features:**
- Modern, clean design
- Responsive layout (mobile-friendly)
- Color scheme: Blue (#3498db), Green (#27ae60), Dark (#2c3e50)
- Reusable components (buttons, cards, forms, tables)
- Hover effects and transitions
- Grid layout for products
- Alert messages styling

**Components:**
- Header with navigation
- Buttons (primary, success, danger, secondary)
- Forms with validation styling
- Product cards with hover effects
- Tables with alternating rows
- Alert boxes (success, error, info)
- Footer

---

### 8. **app.js** - Common JavaScript
**Utility Functions:**
- `apiCall()` - Generic API request handler
- `getCurrentUser()` - Get logged-in user info
- `isLoggedIn()` - Check authentication
- `isAdmin()` - Check admin role
- `logout()` - Clear session and redirect
- `formatCurrency()` - Format prices
- `formatDate()` - Format timestamps
- `showAlert()` - Display messages

---

## User Flow

### Customer Flow:
1. Visit **index.html** (browse products)
2. Click **Register** → **register.html** (create account)
3. Click **Login** → **login.html** (authenticate)
4. Browse products → Click "Add to Cart"
5. Click **Cart** → **cart.html** (review items)
6. Click "Place Order" → Order created
7. Click **My Orders** → **orders.html** (view history)

### Admin Flow:
1. Login with admin credentials → **login.html**
2. Auto-redirect to **admin.html**
3. Tab 1: Add/Delete products
4. Tab 2: View and manage all orders
5. Update order status (Pending → Confirmed → Shipped → Delivered)

---

## API Integration

All pages use **Fetch API** to communicate with backend:

```javascript
fetch('http://localhost:8080/api/products')
    .then(response => response.json())
    .then(data => console.log(data))
    .catch(error => console.error(error));
```

**API Endpoints Used:**
- GET /api/products
- GET /api/products/search?keyword=
- GET /api/products/category/{category}
- POST /api/users/register
- POST /api/users/login
- POST /api/cart/add
- GET /api/cart/{userId}
- DELETE /api/cart/{cartId}
- POST /api/orders/place
- GET /api/orders/{userId}
- GET /api/orders/all
- PUT /api/orders/{orderId}/status
- POST /api/products
- DELETE /api/products/{id}

---

## Local Storage Usage

**Stored Data:**
- `userId` - User ID (for API calls)
- `username` - Display name
- `userRole` - USER or ADMIN (for access control)

**Access:**
```javascript
localStorage.setItem('userId', '1');
localStorage.getItem('userId');
localStorage.clear(); // Logout
```

---

## Responsive Design

**Breakpoints:**
- Desktop: > 768px (full layout)
- Mobile: ≤ 768px (stacked layout)

**Mobile Optimizations:**
- Vertical navigation menu
- Single column product grid
- Smaller form padding
- Touch-friendly buttons

---

## Security Considerations

⚠️ **Current Implementation (Development):**
- Passwords stored in plain text
- No JWT tokens
- Basic localStorage authentication
- No HTTPS

✅ **Production Recommendations:**
- Implement BCrypt password hashing
- Use JWT for authentication
- Add HTTPS/SSL
- Implement CSRF protection
- Add rate limiting
- Sanitize user inputs

---

## Browser Compatibility

**Tested On:**
- Chrome 90+
- Firefox 88+
- Edge 90+
- Safari 14+

**Required Features:**
- ES6 JavaScript
- Fetch API
- LocalStorage
- CSS Grid
- Flexbox

---

## File Structure

```
src/main/resources/static/
├── index.html       (Home/Products)
├── login.html       (Authentication)
├── register.html    (Sign up)
├── cart.html        (Shopping cart)
├── orders.html      (Order history)
├── admin.html       (Admin panel)
├── style.css        (Styles)
└── app.js           (Common functions)
```

---

## Testing the Frontend

1. Start backend: `mvn spring-boot:run`
2. Open browser: `http://localhost:8080/index.html`
3. Test user registration
4. Test login
5. Browse and search products
6. Add items to cart
7. Place order
8. View order history
9. Login as admin
10. Manage products and orders

---

## Common Issues & Solutions

**Issue 1: CORS Error**
- Solution: Backend has @CrossOrigin enabled

**Issue 2: API not responding**
- Solution: Ensure backend is running on port 8080

**Issue 3: Cart count not updating**
- Solution: Refresh page or check localStorage

**Issue 4: Admin page access denied**
- Solution: Login with admin credentials

---

## Future Enhancements

- Product images upload
- Advanced search filters
- Pagination for products
- User profile page
- Password reset functionality
- Order tracking with timeline
- Product reviews and ratings
- Wishlist feature
- Real-time notifications
- Dark mode toggle
