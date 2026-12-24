package service;

import model.User;
import model.Employee;
import model.Customer;
import model.Account;
import dao.UserDAO;
import dao.EmployeeDAO;
import dao.CustomerDAO;
import dao.AccountDAO;
import java.sql.SQLException;
import java.util.List;

public class EmployeeService {
    private UserDAO userDAO;
    private EmployeeDAO employeeDAO;
    private CustomerDAO customerDAO;
    private AccountDAO accountDAO;
    
    public EmployeeService() {
        this.userDAO = new UserDAO();
        this.employeeDAO = new EmployeeDAO();
        this.customerDAO = new CustomerDAO();
        this.accountDAO = new AccountDAO();
    }
    
    public boolean registerEmployee(String name, String email, String phone, String address, 
                                    String username, String password) throws SQLException {
        
        // Check if username already exists
        if (userDAO.isUsernameExists(username)) {
            throw new SQLException("Username already exists");
        }
        
        // Check if email already exists
        if (employeeDAO.isEmailExists(email)) {
            throw new SQLException("Email already exists");
        }
        
        // Create user
        User user = new User(username, password, "EMPLOYEE");
        if (!userDAO.registerUser(user)) {
            throw new SQLException("Failed to register user");
        }
        
        // Create employee
        Employee employee = new Employee(name, email, phone, address);
        employee.setUserId(user.getId());
        if (!employeeDAO.createEmployee(employee)) {
            throw new SQLException("Failed to create employee");
        }
        
        return true;
    }
    
    public User loginEmployee(String username, String password) throws SQLException {
        return userDAO.login(username, password, "EMPLOYEE");
    }
    
    public Employee getEmployeeByUserId(int userId) throws SQLException {
        return employeeDAO.getEmployeeByUserId(userId);
    }
    
    public Customer searchCustomer(String name) throws SQLException {
        return customerDAO.searchCustomerByName(name);
    }
    
    public Customer getCustomerById(int customerId) throws SQLException {
        return customerDAO.getCustomerById(customerId);
    }
    
    public Account getAccountByCustomerId(int customerId) throws SQLException {
        return accountDAO.getAccountByCustomerId(customerId);
    }
    
    public Account getAccountByAccountNumber(String accountNumber) throws SQLException {
        return accountDAO.getAccountByAccountNumber(accountNumber);
    }
    
    public boolean freezeCustomer(String accountNumber) throws SQLException {
        Account account = accountDAO.getAccountByAccountNumber(accountNumber);
        
        if (account == null) {
            throw new SQLException("Account not found");
        }
        
        if (!"ACTIVE".equals(account.getStatus())) {
            throw new SQLException("Account is not active");
        }
        
        return accountDAO.updateAccountStatus(accountNumber, "FROZEN");
    }
    
    public boolean unfreezeCustomer(String accountNumber) throws SQLException {
        Account account = accountDAO.getAccountByAccountNumber(accountNumber);
        
        if (account == null) {
            throw new SQLException("Account not found");
        }
        
        if (!"FROZEN".equals(account.getStatus())) {
            throw new SQLException("Account is not frozen");
        }
        
        return accountDAO.updateAccountStatus(accountNumber, "ACTIVE");
    }
    
    public boolean blockCustomer(String accountNumber) throws SQLException {
        Account account = accountDAO.getAccountByAccountNumber(accountNumber);
        
        if (account == null) {
            throw new SQLException("Account not found");
        }
        
        if ("BLOCKED".equals(account.getStatus())) {
            throw new SQLException("Account is already blocked");
        }
        
        return accountDAO.updateAccountStatus(accountNumber, "BLOCKED");
    }
}
