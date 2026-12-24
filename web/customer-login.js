document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('customerLoginForm');
    
    form.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (!validateRequiredFields(form)) {
            showError('Please fill in all required fields');
            return;
        }
        
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;
        
        // In a real implementation, this would authenticate with the Java backend
        // For this simple implementation, we'll simulate successful login
        
        // Store user info in localStorage for demo purposes
        localStorage.setItem('currentUser', JSON.stringify({
            username: username,
            role: 'CUSTOMER',
            customerId: 1,
            accountId: 1
        }));
        
        showSuccess('Login successful! Redirecting to dashboard...');
        
        // Redirect to dashboard after 1 second
        setTimeout(() => {
            window.location.href = 'customer-dashboard.html';
        }, 1000);
    });
});
