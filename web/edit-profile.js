document.addEventListener('DOMContentLoaded', function() {
    // Check if user is logged in
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
    if (!currentUser || currentUser.role !== 'CUSTOMER') {
        window.location.href = 'customer-login.html';
        return;
    }
    
    // Simulate loading customer data
    // In a real implementation, this would fetch data from the Java backend
    const customerData = {
        name: 'John Doe',
        email: 'john.doe@example.com',
        phone: '1234567890',
        address: '123 Main St, City, State',
        customerId: currentUser.customerId,
        accountNumber: '1234567890'
    };
    
    // Populate form with current data
    document.getElementById('name').value = customerData.name;
    document.getElementById('email').value = customerData.email;
    document.getElementById('phone').value = customerData.phone;
    document.getElementById('address').value = customerData.address;
    document.getElementById('customerId').textContent = customerData.customerId;
    document.getElementById('accountNumber').textContent = customerData.accountNumber;
    
    const form = document.getElementById('editProfileForm');
    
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
        
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Profile updated successfully!');
        
        // Redirect to dashboard after 2 seconds
        setTimeout(() => {
            window.location.href = 'customer-dashboard.html';
        }, 2000);
    });
});
