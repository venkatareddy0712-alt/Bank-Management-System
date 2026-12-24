document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('customerRegistrationForm');
    
    form.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (!validateRequiredFields(form)) {
            showError('Please fill in all required fields');
            return;
        }
        
        const name = document.getElementById('name').value;
        const email = document.getElementById('email').value;
        const phone = document.getElementById('phone').value;
        const address = document.getElementById('address').value;
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;
        const confirmPassword = document.getElementById('confirmPassword').value;
        const accountType = document.getElementById('accountType').value;
        const initialDeposit = document.getElementById('initialDeposit').value;
        
        // Validate email
        if (!validateEmail(email)) {
            showError('Please enter a valid email address');
            return;
        }
        
        // Validate phone
        if (!validatePhone(phone)) {
            showError('Please enter a valid phone number (10-15 digits)');
            return;
        }
        
        // Validate password
        if (!validatePassword(password)) {
            showError('Password must be at least 6 characters long');
            return;
        }
        
        // Validate password match
        if (password !== confirmPassword) {
            showError('Passwords do not match');
            return;
        }
        
        // Validate initial deposit
        if (!validateAmount(initialDeposit)) {
            showError('Initial deposit must be greater than 0');
            return;
        }
        
        // Since this is a simple Java desktop application, we'll simulate the registration
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Registration successful! Please login with your credentials.');
        
        // Redirect to login page after 2 seconds
        setTimeout(() => {
            window.location.href = 'customer-login.html';
        }, 2000);
    });
});
