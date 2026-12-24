package service;

import model.User;
import model.Customer;
import model.Employee;
import model.Account;
import model.Transaction;
import dao.UserDAO;
import dao.CustomerDAO;
import dao.EmployeeDAO;
import dao.AccountDAO;
import dao.TransactionDAO;
import java.sql.SQLException;
import java.util.List;

public class AccountService {
    private UserDAO userDAO;
    private CustomerDAO customerDAO;
    private EmployeeDAO employeeDAO;
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;
    
    public AccountService() {
        this.userDAO = new UserDAO();
        this.customerDAO = new CustomerDAO();
        this.employeeDAO = new EmployeeDAO();
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
    }
    
    public User loginAdmin(String username, String password) throws SQLException {
        return userDAO.login(username, password, "ADMIN");
    }
    
    public List<Customer> getAllCustomers() throws SQLException {
        return customerDAO.getAllCustomers();
    }
    
    public Customer getCustomerById(int customerId) throws SQLException {
        return customerDAO.getCustomerById(customerId);
    }
    
    public Account getAccountByCustomerId(int customerId) throws SQLException {
        return accountDAO.getAccountByCustomerId(customerId);
    }
    
    public boolean deleteCustomer(int customerId) throws SQLException {
        Customer customer = customerDAO.getCustomerById(customerId);
        
        if (customer == null) {
            throw new SQLException("Customer not found");
        }
        
        // Delete user (this will cascade delete customer and account)
        return userDAO.deleteUser(customer.getUserId());
    }
    
    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.getAllEmployees();
    }
    
    public Employee getEmployeeById(int employeeId) throws SQLException {
        return employeeDAO.getEmployeeById(employeeId);
    }
    
    public boolean deleteEmployee(int employeeId) throws SQLException {
        Employee employee = employeeDAO.getEmployeeById(employeeId);
        
        if (employee == null) {
            throw new SQLException("Employee not found");
        }
        
        // Delete user (this will cascade delete employee)
        return userDAO.deleteUser(employee.getUserId());
    }
    
    public List<Transaction> getAllTransactions() throws SQLException {
        return transactionDAO.getAllTransactions();
    }
    
    public List<Account> getAllAccounts() throws SQLException {
        return accountDAO.getAllAccounts();
    }
}
