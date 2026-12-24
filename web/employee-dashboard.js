document.addEventListener('DOMContentLoaded', function() {
    // Check if user is logged in
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
    if (!currentUser || currentUser.role !== 'EMPLOYEE') {
        window.location.href = 'employee-login.html';
        return;
    }
    
    // Simulate loading employee data
    // In a real implementation, this would fetch data from the Java backend
    const employeeData = {
        name: 'Jane Smith',
        employeeId: currentUser.employeeId
    };
    
    // Update dashboard with employee data
    document.getElementById('employeeName').textContent = employeeData.name;
    document.getElementById('employeeId').textContent = employeeData.employeeId;
    
    // Handle search customer
    document.getElementById('searchCustomerBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        const customerName = prompt('Enter customer name to search:');
        if (!customerName) return;
        
        // In a real implementation, this would make an API call to the Java backend
        // For demo purposes, we'll simulate finding a customer
        const customerResult = {
            customerId: 1,
            name: 'John Doe',
            email: 'john.doe@example.com',
            phone: '1234567890',
            address: '123 Main St, City, State',
            accountNumber: '1234567890',
            accountType: 'SAVINGS',
            balance: '5000.00',
            status: 'ACTIVE'
        };
        
        const resultDiv = document.getElementById('customerSearchResult');
        const detailsDiv = document.getElementById('customerDetails');
        
        detailsDiv.innerHTML = `
            <p><strong>Customer ID:</strong> ${customerResult.customerId}</p>
            <p><strong>Name:</strong> ${customerResult.name}</p>
            <p><strong>Email:</strong> ${customerResult.email}</p>
            <p><strong>Phone:</strong> ${customerResult.phone}</p>
            <p><strong>Address:</strong> ${customerResult.address}</p>
            <p><strong>Account Number:</strong> ${customerResult.accountNumber}</p>
            <p><strong>Account Type:</strong> ${customerResult.accountType}</p>
            <p><strong>Balance:</strong> $${customerResult.balance}</p>
            <p><strong>Status:</strong> ${customerResult.status}</p>
        `;
        
        resultDiv.style.display = 'block';
    });
    
    // Handle freeze customer
    document.getElementById('freezeCustomerBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        const accountNumber = prompt('Enter account number to freeze:');
        if (!accountNumber) return;
        
        if (confirm('Are you sure you want to freeze account ' + accountNumber + '?')) {
            // In a real implementation, this would make an API call to the Java backend
            showSuccess('Account ' + accountNumber + ' has been frozen successfully');
        }
    });
    
    // Handle unfreeze customer
    document.getElementById('unfreezeCustomerBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        const accountNumber = prompt('Enter account number to unfreeze:');
        if (!accountNumber) return;
        
        if (confirm('Are you sure you want to unfreeze account ' + accountNumber + '?')) {
            // In a real implementation, this would make an API call to the Java backend
            showSuccess('Account ' + accountNumber + ' has been unfrozen successfully');
        }
    });
    
    // Handle block customer
    document.getElementById('blockCustomerBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        const accountNumber = prompt('Enter account number to block:');
        if (!accountNumber) return;
        
        if (confirm('Are you sure you want to block account ' + accountNumber + '?')) {
            // In a real implementation, this would make an API call to the Java backend
            showSuccess('Account ' + accountNumber + ' has been blocked successfully');
        }
    });
    
    // Handle logout
    document.getElementById('logoutBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        if (confirm('Are you sure you want to logout?')) {
            localStorage.removeItem('currentUser');
            window.location.href = 'index.html';
        }
    });
});
