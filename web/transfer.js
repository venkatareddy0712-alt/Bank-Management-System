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
    
    const form = document.getElementById('transferForm');
    
    form.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (!validateRequiredFields(form)) {
            showError('Please fill in all required fields');
            return;
        }
        
        const receiverAccountNumber = document.getElementById('receiverAccountNumber').value;
        const amount = document.getElementById('amount').value;
        
        // Validate receiver account number
        if (receiverAccountNumber.length !== 10) {
            showError('Please enter a valid 10-digit account number');
            return;
        }
        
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
        
        // Check if transferring to same account
        if (receiverAccountNumber === '1234567890') { // Simulated current account
            showError('Cannot transfer to your own account');
            return;
        }
        
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Transfer successful! Amount: $' + amount + ' to account: ' + receiverAccountNumber);
        
        // Redirect to dashboard after 2 seconds
        setTimeout(() => {
            window.location.href = 'customer-dashboard.html';
        }, 2000);
    });
});
