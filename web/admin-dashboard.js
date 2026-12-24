document.addEventListener('DOMContentLoaded', function() {
    // Check if user is logged in
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
    if (!currentUser || currentUser.role !== 'ADMIN') {
        window.location.href = 'admin-login.html';
        return;
    }
    
    // Tab switching functionality
    const tabBtns = document.querySelectorAll('.tab-btn');
    const tabContents = document.querySelectorAll('.tab-content');
    
    tabBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            // Remove active class from all tabs
            tabBtns.forEach(b => b.classList.remove('active'));
            tabContents.forEach(c => c.classList.remove('active'));
            
            // Add active class to clicked tab
            this.classList.add('active');
            const tabId = this.getAttribute('data-tab') + '-tab';
            document.getElementById(tabId).classList.add('active');
            
            // Load data for the active tab
            const tabName = this.getAttribute('data-tab');
            loadTabData(tabName);
        });
    });
    
    // Load initial data for customers tab
    loadTabData('customers');
    
    // Handle logout
    document.getElementById('logoutBtn').addEventListener('click', function(e) {
        e.preventDefault();
        
        if (confirm('Are you sure you want to logout?')) {
            localStorage.removeItem('currentUser');
            window.location.href = 'index.html';
        }
    });
    
    function loadTabData(tabName) {
        switch(tabName) {
            case 'customers':
                loadCustomers();
                break;
            case 'employees':
                loadEmployees();
                break;
            case 'transactions':
                loadTransactions();
                break;
        }
    }
    
    function loadCustomers() {
        // Simulate loading customer data
        // In a real implementation, this would fetch data from the Java backend
        const customers = [
            {
                customerId: 1,
                name: 'John Doe',
                email: 'john.doe@example.com',
                phone: '1234567890'
            },
            {
                customerId: 2,
                name: 'Jane Smith',
                email: 'jane.smith@example.com',
                phone: '0987654321'
            }
        ];
        
        const tbody = document.getElementById('customersBody');
        tbody.innerHTML = '';
        
        if (customers.length === 0) {
            tbody.innerHTML = '<tr><td colspan="5">No customers found</td></tr>';
            return;
        }
        
        customers.forEach(customer => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${customer.customerId}</td>
                <td>${customer.name}</td>
                <td>${customer.email}</td>
                <td>${customer.phone}</td>
                <td>
                    <button class="delete-btn" onclick="deleteCustomer(${customer.customerId})">Delete</button>
                </td>
            `;
            tbody.appendChild(row);
        });
    }
    
    function loadEmployees() {
        // Simulate loading employee data
        // In a real implementation, this would fetch data from the Java backend
        const employees = [
            {
                employeeId: 1,
                name: 'Alice Johnson',
                email: 'alice.johnson@example.com',
                phone: '5551234567'
            },
            {
                employeeId: 2,
                name: 'Bob Williams',
                email: 'bob.williams@example.com',
                phone: '5559876543'
            }
        ];
        
        const tbody = document.getElementById('employeesBody');
        tbody.innerHTML = '';
        
        if (employees.length === 0) {
            tbody.innerHTML = '<tr><td colspan="5">No employees found</td></tr>';
            return;
        }
        
        employees.forEach(employee => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${employee.employeeId}</td>
                <td>${employee.name}</td>
                <td>${employee.email}</td>
                <td>${employee.phone}</td>
                <td>
                    <button class="delete-btn" onclick="deleteEmployee(${employee.employeeId})">Delete</button>
                </td>
            `;
            tbody.appendChild(row);
        });
    }
    
    function loadTransactions() {
        // Simulate loading transaction data
        // In a real implementation, this would fetch data from the Java backend
        const transactions = [
            {
                transactionId: 1,
                accountId: 1,
                type: 'DEPOSIT',
                amount: '5000.00',
                date: '2024-01-15 10:30:00'
            },
            {
                transactionId: 2,
                accountId: 1,
                type: 'WITHDRAW',
                amount: '500.00',
                date: '2024-01-16 14:20:00'
            },
            {
                transactionId: 3,
                accountId: 2,
                type: 'TRANSFER_IN',
                amount: '1000.00',
                date: '2024-01-17 09:15:00'
            }
        ];
        
        const tbody = document.getElementById('transactionsBody');
        tbody.innerHTML = '';
        
        if (transactions.length === 0) {
            tbody.innerHTML = '<tr><td colspan="5">No transactions found</td></tr>';
            return;
        }
        
        transactions.forEach(transaction => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${transaction.transactionId}</td>
                <td>${transaction.accountId}</td>
                <td>${transaction.type}</td>
                <td>$${transaction.amount}</td>
                <td>${transaction.date}</td>
            `;
            tbody.appendChild(row);
        });
    }
});

// Make delete functions global
window.deleteCustomer = function(customerId) {
    if (confirm('Are you sure you want to delete customer ' + customerId + '?')) {
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Customer ' + customerId + ' has been deleted successfully');
        
        // Reload the customers data
        const tabBtns = document.querySelectorAll('.tab-btn');
        tabBtns.forEach(btn => {
            if (btn.getAttribute('data-tab') === 'customers') {
                btn.click();
            }
        });
    }
};

window.deleteEmployee = function(employeeId) {
    if (confirm('Are you sure you want to delete employee ' + employeeId + '?')) {
        // In a real implementation, this would make an API call to the Java backend
        showSuccess('Employee ' + employeeId + ' has been deleted successfully');
        
        // Reload the employees data
        const tabBtns = document.querySelectorAll('.tab-btn');
        tabBtns.forEach(btn => {
            if (btn.getAttribute('data-tab') === 'employees') {
                btn.click();
            }
        });
    }
};
