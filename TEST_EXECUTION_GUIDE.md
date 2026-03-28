# Test Execution Guide

## Prerequisites

Before running tests, ensure:
- ✅ Java 17 installed
- ✅ Maven installed
- ✅ MySQL running
- ✅ Chrome browser installed
- ✅ Application built successfully (`mvn clean install`)

---

## 1. Running Unit Tests

### Run All Unit Tests:
```bash
mvn test
```

### Run Specific Test Class:
```bash
# User Service Tests
mvn test -Dtest=UserServiceTest

# Product Service Tests
mvn test -Dtest=ProductServiceTest

# Order Service Tests
mvn test -Dtest=OrderServiceTest
```

### Run Specific Test Method:
```bash
mvn test -Dtest=UserServiceTest#testRegisterUser_Success
```

### Generate Test Report:
```bash
mvn clean test
# Reports generated in: target/surefire-reports/
```

### View Test Results:
- Console output shows pass/fail
- HTML reports in `target/surefire-reports/index.html`
- XML reports in `target/surefire-reports/*.xml`

---

## 2. Running Selenium Automation Tests

### Step 1: Start the Application
```bash
mvn spring-boot:run
```
Wait for message: "E-Commerce Application Started Successfully!"

### Step 2: Run Selenium Tests

#### Run All Selenium Tests:
```bash
mvn test -Dtest=LoginTest,ProductTest,OrderTest
```

#### Run Individual Test Classes:
```bash
# Login Tests
mvn test -Dtest=LoginTest

# Product Tests
mvn test -Dtest=ProductTest

# Order Tests
mvn test -Dtest=OrderTest
```

#### Run with TestNG XML:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Step 3: View Selenium Test Results:
- Console output shows test execution
- TestNG reports in `test-output/index.html`
- Screenshots (if configured) in `test-output/screenshots/`

### Troubleshooting Selenium Tests:

**Issue: ChromeDriver not found**
- Solution: WebDriverManager handles this automatically

**Issue: Element not found**
- Solution: Increase wait time in test
- Check if application is running

**Issue: Tests fail randomly**
- Solution: Add explicit waits
- Check network speed

---

## 3. Running API Tests (Postman)

### Step 1: Start the Application
```bash
mvn spring-boot:run
```

### Step 2: Import Postman Collection
1. Open Postman
2. Click **Import**
3. Select file: `postman/ecommerce-api-collection.json`
4. Collection imported successfully

### Step 3: Test APIs

#### Test Order:
1. **User APIs:**
   - Register User
   - Login User
   - Get User by ID

2. **Product APIs:**
   - Get All Products
   - Search Products
   - Filter by Category

3. **Cart APIs:**
   - Add to Cart
   - Get Cart
   - Get Cart Total

4. **Order APIs:**
   - Place Order
   - Get Orders
   - Update Order Status

### Step 4: Verify Results
- Check status codes (200, 201, 400, 404)
- Verify response body
- Check error messages

### Run Collection:
1. Click on collection name
2. Click **Run**
3. Select all requests
4. Click **Run E-Commerce API Collection**
5. View results

---

## 4. Running Manual Tests

### Step 1: Open Test Cases
- Open `test-cases/manual-test-cases.csv` in Excel

### Step 2: Start Application
```bash
mvn spring-boot:run
```

### Step 3: Execute Test Cases

For each test case:
1. Read Test Scenario
2. Follow Test Steps
3. Use provided Test Data
4. Compare with Expected Result
5. Record Actual Result
6. Mark Status (Pass/Fail)

### Step 4: Log Defects
If test fails:
1. Note Test Case ID
2. Describe issue
3. Add screenshots
4. Record steps to reproduce

---

## 5. Complete Test Execution Flow

### Full Testing Cycle:

```bash
# Step 1: Clean and build
mvn clean install

# Step 2: Run unit tests
mvn test

# Step 3: Start application
mvn spring-boot:run

# In another terminal:

# Step 4: Run Selenium tests
mvn test -Dtest=LoginTest,ProductTest,OrderTest

# Step 5: Test APIs in Postman
# (Manual step - use Postman)

# Step 6: Execute manual test cases
# (Manual step - use Excel)
```

---

## 6. Test Reports

### Unit Test Reports:
```
target/surefire-reports/
├── TEST-UserServiceTest.xml
├── TEST-ProductServiceTest.xml
├── TEST-OrderServiceTest.xml
└── index.html
```

### Selenium Test Reports:
```
test-output/
├── index.html
├── emailable-report.html
└── testng-results.xml
```

### Manual Test Reports:
```
test-cases/
└── manual-test-cases.csv (update status column)
```

---

## 7. Continuous Integration (CI)

### GitHub Actions Example:

```yaml
name: Run Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v2
    
    - name: Set up JDK 17
      uses: actions/setup-java@v2
      with:
        java-version: '17'
    
    - name: Build with Maven
      run: mvn clean install
    
    - name: Run Unit Tests
      run: mvn test
    
    - name: Upload Test Reports
      uses: actions/upload-artifact@v2
      with:
        name: test-reports
        path: target/surefire-reports/
```

---

## 8. Test Metrics

### Track These Metrics:

1. **Test Execution:**
   - Total tests: 117
   - Passed: ?
   - Failed: ?
   - Success rate: ?%

2. **Code Coverage:**
   - Line coverage: ?%
   - Branch coverage: ?%
   - Method coverage: ?%

3. **Defects:**
   - Total defects: ?
   - Critical: ?
   - Major: ?
   - Minor: ?

4. **Execution Time:**
   - Unit tests: ? seconds
   - Selenium tests: ? minutes
   - Total time: ? minutes

---

## 9. Best Practices

### Before Running Tests:
✅ Ensure database is clean
✅ Application is running
✅ No other process using port 8080
✅ Chrome browser is updated

### During Test Execution:
✅ Don't interact with browser during Selenium tests
✅ Monitor console for errors
✅ Check logs for failures

### After Test Execution:
✅ Review test reports
✅ Log defects
✅ Update test cases
✅ Archive reports

---

## 10. Quick Commands Reference

```bash
# Build project
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=LoginTest

# Run with coverage
mvn clean test jacoco:report

# Start application
mvn spring-boot:run

# Package application
mvn package

# Skip tests during build
mvn clean install -DskipTests
```

---

## 11. Troubleshooting

### Common Issues:

**Issue 1: Tests fail with "Connection refused"**
- Solution: Ensure application is running on port 8080

**Issue 2: Database errors**
- Solution: Check MySQL is running and credentials are correct

**Issue 3: Selenium tests timeout**
- Solution: Increase wait time or check application performance

**Issue 4: Port already in use**
- Solution: Kill process using port 8080 or change port

**Issue 5: Maven build fails**
- Solution: Run `mvn clean` and try again

---

## 12. Test Data

### Default Test Accounts:

**Admin:**
- Username: admin
- Password: admin123

**User:**
- Username: john_doe
- Password: user123

### Sample Products:
- 8 products pre-loaded
- Categories: Electronics, Clothing, Footwear, Accessories

---

## 13. Support

For issues:
1. Check console logs
2. Review test reports
3. Check application logs
4. Verify test data
5. Contact development team

---

## Summary

This guide covers all testing activities:
- ✅ Unit Testing (32 tests)
- ✅ Selenium Testing (13 tests)
- ✅ API Testing (22 endpoints)
- ✅ Manual Testing (50 test cases)

**Total: 117 test cases**

Follow this guide to execute all tests successfully!
