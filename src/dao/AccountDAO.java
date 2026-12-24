package dao;

import model.Account;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AccountDAO {
    
    public boolean createAccount(Account account) throws SQLException {
        String sql = "INSERT INTO accounts (customer_id, account_number, account_type, balance, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, account.getCustomerId());
            pstmt.setString(2, account.getAccountNumber());
            pstmt.setString(3, account.getAccountType());
            pstmt.setBigDecimal(4, account.getBalance());
            pstmt.setString(5, account.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        account.setAccountId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }
    
    public Account getAccountByCustomerId(int customerId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Account account = new Account();
                    account.setAccountId(rs.getInt("account_id"));
                    account.setCustomerId(rs.getInt("customer_id"));
                    account.setAccountNumber(rs.getString("account_number"));
                    account.setAccountType(rs.getString("account_type"));
                    account.setBalance(rs.getBigDecimal("balance"));
                    account.setStatus(rs.getString("status"));
                    return account;
                }
            }
        }
        return null;
    }
    
    public Account getAccountByAccountNumber(String accountNumber) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, accountNumber);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Account account = new Account();
                    account.setAccountId(rs.getInt("account_id"));
                    account.setCustomerId(rs.getInt("customer_id"));
                    account.setAccountNumber(rs.getString("account_number"));
                    account.setAccountType(rs.getString("account_type"));
                    account.setBalance(rs.getBigDecimal("balance"));
                    account.setStatus(rs.getString("status"));
                    return account;
                }
            }
        }
        return null;
    }
    
    public Account getAccountById(int accountId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Account account = new Account();
                    account.setAccountId(rs.getInt("account_id"));
                    account.setCustomerId(rs.getInt("customer_id"));
                    account.setAccountNumber(rs.getString("account_number"));
                    account.setAccountType(rs.getString("account_type"));
                    account.setBalance(rs.getBigDecimal("balance"));
                    account.setStatus(rs.getString("status"));
                    return account;
                }
            }
        }
        return null;
    }
    
    public boolean updateBalance(int accountId, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBigDecimal(1, newBalance);
            pstmt.setInt(2, accountId);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updateAccountStatus(String accountNumber, String newStatus) throws SQLException {
        String sql = "UPDATE accounts SET status = ? WHERE account_number = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newStatus);
            pstmt.setString(2, accountNumber);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public List<Account> getAllAccounts() throws SQLException {
        String sql = "SELECT * FROM accounts";
        List<Account> accounts = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("account_id"));
                account.setCustomerId(rs.getInt("customer_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setAccountType(rs.getString("account_type"));
                account.setBalance(rs.getBigDecimal("balance"));
                account.setStatus(rs.getString("status"));
                accounts.add(account);
            }
        }
        return accounts;
    }
    
    public String generateAccountNumber() throws SQLException {
        String accountNumber;
        Random random = new Random();
        
        do {
            accountNumber = String.format("%010d", random.nextInt(1000000000));
        } while (getAccountByAccountNumber(accountNumber) != null);
        
        return accountNumber;
    }
}
