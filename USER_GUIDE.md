# User Guide - E-Commerce Application

## Getting Started

### Step 1: Access the Application
1. Ensure the backend is running: `mvn spring-boot:run`
2. Open your web browser
3. Navigate to: `http://localhost:8080/index.html`

---

## For Customers

### 1. Registration (First Time Users)

**Steps:**
1. Click **"Register"** in the navigation menu
2. Fill in the registration form:
   - Username (minimum 3 characters)
   - Email (valid email format)
   - Password (minimum 6 characters)
   - Confirm Password
3. Click **"Register"** button
4. You'll be redirected to the login page

**Note:** Username and email must be unique.

---

### 2. Login

**Steps:**
1. Click **"Login"** in the navigation menu
2. Enter your username and password
3. Click **"Login"** button
4. You'll be redirected to the home page

**Test Account:**
- Username: `john_doe`
- Password: `user123`

---

### 3. Browse Products

**Home Page Features:**
- View all available products
- Each product shows:
  - Product name
  - Description
  - Price
  - Available stock
  - Category

**Search Products:**
1. Type keyword in search box
2. Click **"Search"** button
3. Results will be filtered

**Filter by Category:**
- Click category buttons: Electronics, Clothing, Footwear, Accessories
- Click **"Show All"** to reset filters

---

### 4. Add Products to Cart

**Steps:**
1. Browse products on home page
2. Click **"Add to Cart"** button on desired product
3. Success message will appear
4. Cart count in navigation will update

**Note:** You must be logged in to add items to cart.

---

### 5. View Shopping Cart

**Steps:**
1. Click **"Cart"** in navigation menu
2. Review your cart items:
   - Product name
   - Price per item
   - Quantity
   - Subtotal
3. View total amount at bottom

**Cart Actions:**
- **Remove**: Delete individual item
- **Clear Cart**: Remove all items
- **Place Order**: Proceed to checkout

---

### 6. Place an Order

**Steps:**
1. Go to cart page
2. Review items and total
3. Click **"Place Order"** button
4. Confirm the order
5. Success message appears
6. Cart is automatically cleared
7. You'll be redirected to orders page

**What Happens:**
- Order is created with status "PENDING"
- Product stock is reduced
- Cart is emptied
- Order appears in your order history

---

### 7. View Order History

**Steps:**
1. Click **"My Orders"** in navigation
2. View all your orders with:
   - Order number
   - Order date
   - Order status (color-coded)
   - Items ordered
   - Total amount

**Order Status:**
- 🟠 **PENDING** - Order received
- 🔵 **CONFIRMED** - Order confirmed
- 🟣 **SHIPPED** - Order shipped
- 🟢 **DELIVERED** - Order delivered
- 🔴 **CANCELLED** - Order cancelled

---

### 8. Logout

**Steps:**
1. Click **"Logout"** in navigation
2. You'll be redirected to login page
3. Session data is cleared

---

## For Administrators

### 1. Admin Login

**Steps:**
1. Go to login page
2. Use admin credentials:
   - Username: `admin`
   - Password: `admin123`
3. You'll be automatically redirected to Admin Panel

---

### 2. Manage Products

**Add New Product:**
1. Go to Admin Panel
2. Click **"Manage Products"** tab
3. Fill in product form:
   - Product Name
   - Price
   - Stock quantity
   - Category (dropdown)
   - Description
4. Click **"Add Product"** button
5. Product appears in products table

**Delete Product:**
1. Scroll to products table
2. Find product to delete
3. Click **"Delete"** button
4. Confirm deletion
5. Product is removed

---

### 3. Manage Orders

**View All Orders:**
1. Click **"View All Orders"** tab
2. See all customer orders with:
   - Order ID
   - Customer username
   - Order date
   - Total amount
   - Current status
   - Order items list

**Update Order Status:**
1. Find the order
2. Click status dropdown
3. Select new status:
   - Pending
   - Confirmed
   - Shipped
   - Delivered
   - Cancelled
4. Status updates automatically
5. Customer can see updated status

---

## Tips & Best Practices

### For Customers:
✅ Keep your password secure
✅ Review cart before placing order
✅ Check order status regularly
✅ Contact admin if order issues occur

### For Admins:
✅ Update order status promptly
✅ Keep product stock updated
✅ Monitor pending orders
✅ Remove out-of-stock products

---

## Troubleshooting

### Problem: Can't login
**Solution:**
- Check username and password
- Ensure account is registered
- Try test account credentials

### Problem: Can't add to cart
**Solution:**
- Ensure you're logged in
- Check if product is in stock
- Refresh the page

### Problem: Cart is empty after adding items
**Solution:**
- Check if you're logged in
- Verify localStorage is enabled
- Try adding items again

### Problem: Order not appearing
**Solution:**
- Refresh orders page
- Check if order was successfully placed
- Verify you're logged in with correct account

### Problem: Admin panel access denied
**Solution:**
- Ensure you're logged in with admin account
- Use credentials: admin / admin123
- Logout and login again

---

## Keyboard Shortcuts

- **Tab** - Navigate form fields
- **Enter** - Submit forms
- **Esc** - Close alerts (auto-close after 3 seconds)

---

## Mobile Usage

The application is mobile-responsive:
- Navigation menu stacks vertically
- Product grid adjusts to screen size
- Forms are touch-friendly
- Buttons are larger for easy tapping

**Recommended:** Use in portrait mode for best experience

---

## Data Privacy

**What we store:**
- Username, email, password
- Order history
- Cart items (temporary)

**What we don't store:**
- Payment information (not implemented)
- Browsing history
- Personal documents

---

## Support

For issues or questions:
1. Check this user guide
2. Review error messages
3. Check browser console (F12)
4. Contact system administrator

---

## Quick Reference

| Action | Page | Login Required |
|--------|------|----------------|
| Browse Products | index.html | No |
| Search Products | index.html | No |
| Register | register.html | No |
| Login | login.html | No |
| Add to Cart | index.html | Yes |
| View Cart | cart.html | Yes |
| Place Order | cart.html | Yes |
| View Orders | orders.html | Yes |
| Admin Panel | admin.html | Yes (Admin) |

---

## System Requirements

**Browser:**
- Chrome 90+
- Firefox 88+
- Safari 14+
- Edge 90+

**Internet Connection:**
- Required for API calls
- Local network sufficient

**Screen Resolution:**
- Minimum: 320px width
- Recommended: 1024px or higher

---

## Version Information

- Application Version: 1.0.0
- Last Updated: 2024
- Compatible with: Java 17, Spring Boot 3.1.5
