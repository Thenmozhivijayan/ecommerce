// Common JavaScript functions for E-Commerce application

// API Base URL
const API_BASE_URL = 'http://localhost:8080/api';

// Utility function to make API calls
async function apiCall(endpoint, method = 'GET', body = null) {
    const options = {
        method: method,
        headers: {
            'Content-Type': 'application/json'
        }
    };

    if (body) {
        options.body = JSON.stringify(body);
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, options);
        return await response.json();
    } catch (error) {
        console.error('API call error:', error);
        throw error;
    }
}

// Get current user from localStorage
function getCurrentUser() {
    return {
        id: localStorage.getItem('userId'),
        username: localStorage.getItem('username'),
        role: localStorage.getItem('userRole')
    };
}

// Check if user is logged in
function isLoggedIn() {
    return localStorage.getItem('userId') !== null;
}

// Check if user is admin
function isAdmin() {
    return localStorage.getItem('userRole') === 'ADMIN';
}

// Logout function
function logout() {
    localStorage.clear();
    window.location.href = 'login.html';
}

// Format currency
function formatCurrency(amount) {
    return `$${parseFloat(amount).toFixed(2)}`;
}

// Format date
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleDateString() + ' ' + date.toLocaleTimeString();
}

// Show alert message
function showAlert(message, type = 'info') {
    const alertContainer = document.getElementById('alertContainer');
    if (!alertContainer) return;

    const alertClass = {
        'success': 'alert-success',
        'error': 'alert-error',
        'info': 'alert-info'
    }[type] || 'alert-info';

    alertContainer.innerHTML = `
        <div class="alert ${alertClass}">
            ${message}
        </div>
    `;

    setTimeout(() => {
        alertContainer.innerHTML = '';
    }, 3000);
}

// Validate email format
function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

// Validate password strength
function isStrongPassword(password) {
    return password.length >= 6;
}

// Local storage helpers
const storage = {
    set: (key, value) => localStorage.setItem(key, value),
    get: (key) => localStorage.getItem(key),
    remove: (key) => localStorage.removeItem(key),
    clear: () => localStorage.clear()
};

// Export functions for use in other scripts
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        apiCall,
        getCurrentUser,
        isLoggedIn,
        isAdmin,
        logout,
        formatCurrency,
        formatDate,
        showAlert,
        isValidEmail,
        isStrongPassword,
        storage
    };
}
