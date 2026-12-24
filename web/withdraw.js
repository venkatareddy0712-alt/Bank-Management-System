document.addEventListener('DOMContentLoaded', function() {
    // Check if user is logged in
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
    if (!currentUser || currentUser.role !== 'CUSTOMER') {
        window.location.href = 'customer-login.html';
        return;
    }
    
    // Simulate loading current balance
    // In a real implementation, this would fetch data from the Java backend
    const currentBalance = '5000.00';
    document.getElementById('currentBalance').textContent = currentBalance;
    
    const form = document.getElementById('withdrawForm');
    
    form.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (!validateRequiredFields(form)) {
            showError('Please fill in all required fields');
            return;
        }
        
        const amount = document.getElementById('amount').value;
        
        // Validate amount
        if (!validateAmount(amount)) {
            showError('Amount must be greater than 0');
            return;
        }
        
        // Check sufficient balance
        if (parseFloat(amount) > parseFloat(currentBalance)) {
            showError('Insufficient balance');
            return;
        }
        
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Withdrawal successful! Amount: $' + amount);
        
        // Redirect to dashboard after 2 seconds
        setTimeout(() => {
            window.location.href = 'customer-dashboard.html';
        }, 2000);
    });
});
