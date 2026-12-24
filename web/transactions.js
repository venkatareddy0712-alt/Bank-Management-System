document.addEventListener('DOMContentLoaded', function() {
    // Check if user is logged in
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
    if (!currentUser || currentUser.role !== 'CUSTOMER') {
        window.location.href = 'customer-login.html';
        return;
    }
    
    // Simulate loading transaction data
    // In a real implementation, this would fetch data from the Java backend
    const transactions = [
        {
            transactionId: 1,
            type: 'DEPOSIT',
            amount: '5000.00',
            description: 'Initial deposit',
            date: '2024-01-15 10:30:00'
        },
        {
            transactionId: 2,
            type: 'WITHDRAW',
            amount: '500.00',
            description: 'ATM withdrawal',
            date: '2024-01-16 14:20:00'
        },
        {
            transactionId: 3,
            type: 'TRANSFER_OUT',
            amount: '1000.00',
            description: 'Transfer to 9876543210',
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
            <td>${transaction.type}</td>
            <td>$${transaction.amount}</td>
            <td>${transaction.description}</td>
            <td>${transaction.date}</td>
        `;
        tbody.appendChild(row);
    });
});
