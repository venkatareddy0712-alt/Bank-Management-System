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
        customerId: currentUser.customerId,
        accountNumber: '1234567890',
        accountType: 'SAVINGS',
        balance: '5000.00',
        status: 'ACTIVE'
    };
    
    // Update dashboard with customer data
    document.getElementById('customerName').textContent = customerData.name;
    document.getElementById('customerId').textContent = customerData.customerId;
    document.getElementById('accountNumber').textContent = customerData.accountNumber;
    document.getElementById('accountType').textContent = customerData.accountType;
    document.getElementById('balance').textContent = customerData.balance;
    document.getElementById('accountStatus').textContent = customerData.status;
    
    // Handle logout
    document.getElementById('logoutBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        if (confirm('Are you sure you want to logout?')) {
            localStorage.removeItem('currentUser');
            window.location.href = 'index.html';
        }
    });
});
