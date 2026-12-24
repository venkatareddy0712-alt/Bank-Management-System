package service;

import model.User;
import model.Customer;
import model.Account;
import model.Transaction;
import dao.UserDAO;
import dao.CustomerDAO;
import dao.AccountDAO;
import dao.TransactionDAO;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.sql.Connection;
import util.DBConnection;

public class CustomerService {
    private UserDAO userDAO;
    private CustomerDAO customerDAO;
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;
    
    public CustomerService() {
        this.userDAO = new UserDAO();
        this.customerDAO = new CustomerDAO();
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
    }
    
    public boolean registerCustomer(String name, String email, String phone, String address, 
                                    String username, String password, String accountType, 
                                    BigDecimal initialDeposit) throws SQLException {
        
        // Check if username already exists
        if (userDAO.isUsernameExists(username)) {
            throw new SQLException("Username already exists");
        }
        
        // Check if email already exists
        if (customerDAO.isEmailExists(email)) {
            throw new SQLException("Email already exists");
        }
        
        // Create user
        User user = new User(username, password, "CUSTOMER");
        if (!userDAO.registerUser(user)) {
            throw new SQLException("Failed to register user");
        }
        
        // Create customer
        Customer customer = new Customer(name, email, phone, address);
        customer.setUserId(user.getId());
        if (!customerDAO.createCustomer(customer)) {
            throw new SQLException("Failed to create customer");
        }
        
        // Create account
        String accountNumber = accountDAO.generateAccountNumber();
        Account account = new Account(customer.getCustomerId(), accountNumber, accountType, initialDeposit, "ACTIVE");
        if (!accountDAO.createAccount(account)) {
            throw new SQLException("Failed to create account");
        }
        
        // Create initial deposit transaction
        Transaction transaction = new Transaction(account.getAccountId(), "DEPOSIT", initialDeposit, "Initial deposit");
        transactionDAO.createTransaction(transaction);
        
        return true;
    }
    
    public User loginCustomer(String username, String password) throws SQLException {
        return userDAO.login(username, password, "CUSTOMER");
    }
    
    public Customer getCustomerByUserId(int userId) throws SQLException {
        return customerDAO.getCustomerByUserId(userId);
    }
    
    public Account getAccountByCustomerId(int customerId) throws SQLException {
        return accountDAO.getAccountByCustomerId(customerId);
    }
    
    public boolean deposit(int accountId, BigDecimal amount) throws SQLException {
        Account account = accountDAO.getAccountById(accountId);
        
        if (account == null) {
            throw new SQLException("Account not found");
        }
        
        if (!"ACTIVE".equals(account.getStatus())) {
            throw new SQLException("Account is not active");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("Amount must be greater than 0");
        }
        
        BigDecimal newBalance = account.getBalance().add(amount);
        
        if (!accountDAO.updateBalance(accountId, newBalance)) {
            throw new SQLException("Failed to update balance");
        }
        
        Transaction transaction = new Transaction(accountId, "DEPOSIT", amount, "Deposit");
        transactionDAO.createTransaction(transaction);
        
        return true;
    }
    
    public boolean withdraw(int accountId, BigDecimal amount) throws SQLException {
        Account account = accountDAO.getAccountById(accountId);
        
        if (account == null) {
            throw new SQLException("Account not found");
        }
        
        if (!"ACTIVE".equals(account.getStatus())) {
            throw new SQLException("Account is not active");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("Amount must be greater than 0");
        }
        
        if (account.getBalance().compareTo(amount) < 0) {
            throw new SQLException("Insufficient balance");
        }
        
        BigDecimal newBalance = account.getBalance().subtract(amount);
        
        if (!accountDAO.updateBalance(accountId, newBalance)) {
            throw new SQLException("Failed to update balance");
        }
        
        Transaction transaction = new Transaction(accountId, "WITHDRAW", amount, "Withdrawal");
        transactionDAO.createTransaction(transaction);
        
        return true;
    }
    
    public boolean transfer(int senderAccountId, String receiverAccountNumber, BigDecimal amount) throws SQLException {
        Account senderAccount = accountDAO.getAccountById(senderAccountId);
        Account receiverAccount = accountDAO.getAccountByAccountNumber(receiverAccountNumber);
        
        if (senderAccount == null) {
            throw new SQLException("Sender account not found");
        }
        
        if (receiverAccount == null) {
            throw new SQLException("Receiver account not found");
        }
        
        if (senderAccount.getAccountId() == receiverAccount.getAccountId()) {
            throw new SQLException("Cannot transfer to same account");
        }
        
        if (!"ACTIVE".equals(senderAccount.getStatus())) {
            throw new SQLException("Sender account is not active");
        }
        
        if (!"ACTIVE".equals(receiverAccount.getStatus())) {
            throw new SQLException("Receiver account is not active");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("Amount must be greater than 0");
        }
        
        if (senderAccount.getBalance().compareTo(amount) < 0) {
            throw new SQLException("Insufficient balance");
        }
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Deduct from sender
            BigDecimal senderNewBalance = senderAccount.getBalance().subtract(amount);
            if (!accountDAO.updateBalance(senderAccountId, senderNewBalance)) {
                conn.rollback();
                throw new SQLException("Failed to update sender balance");
            }
            
            // Add to receiver
            BigDecimal receiverNewBalance = receiverAccount.getBalance().add(amount);
            if (!accountDAO.updateBalance(receiverAccount.getAccountId(), receiverNewBalance)) {
                conn.rollback();
                throw new SQLException("Failed to update receiver balance");
            }
            
            // Create transactions
            Transaction senderTransaction = new Transaction(senderAccountId, "TRANSFER_OUT", amount, 
                    "Transfer to " + receiverAccountNumber);
            transactionDAO.createTransaction(senderTransaction);
            
            Transaction receiverTransaction = new Transaction(receiverAccount.getAccountId(), "TRANSFER_IN", amount, 
                    "Transfer from " + senderAccount.getAccountNumber());
            transactionDAO.createTransaction(receiverTransaction);
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                DBConnection.closeConnection(conn);
            }
        }
    }
    
    public java.util.List<Transaction> getTransactionHistory(int accountId) throws SQLException {
        return transactionDAO.getTransactionsByAccountId(accountId);
    }
    
    public boolean updateCustomerProfile(Customer customer) throws SQLException {
        return customerDAO.updateCustomer(customer);
    }
}
