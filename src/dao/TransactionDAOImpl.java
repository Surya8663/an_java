package dao;

import dto.TransactionDTO;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {
    
    @Override
    public boolean issueBook(TransactionDTO transaction) {
        String sql = "INSERT INTO transactions (book_id, member_id, issue_date) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, transaction.getBookId());
            pstmt.setInt(2, transaction.getMemberId());
            pstmt.setDate(3, transaction.getIssueDate());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean returnBook(int transactionId) {
        String sql = "UPDATE transactions SET return_date = CURDATE() WHERE txn_id = ? AND return_date IS NULL";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, transactionId);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<TransactionDTO> getAllTransactions() {
        String sql = "SELECT * FROM transactions";
        List<TransactionDTO> transactions = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                TransactionDTO transaction = new TransactionDTO(
                    rs.getInt("txn_id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    @Override
    public List<TransactionDTO> getActiveTransactions() {
        String sql = "SELECT * FROM transactions WHERE return_date IS NULL";
        List<TransactionDTO> transactions = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                TransactionDTO transaction = new TransactionDTO(
                    rs.getInt("txn_id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    @Override
    public List<TransactionDTO> getTransactionsByMember(int memberId) {
        String sql = "SELECT * FROM transactions WHERE member_id = ?";
        List<TransactionDTO> transactions = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                TransactionDTO transaction = new TransactionDTO(
                    rs.getInt("txn_id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    @Override
    public List<TransactionDTO> getActiveTransactionsByMember(int memberId) {
        String sql = "SELECT * FROM transactions WHERE member_id = ? AND return_date IS NULL";
        List<TransactionDTO> transactions = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                TransactionDTO transaction = new TransactionDTO(
                    rs.getInt("txn_id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    @Override
    public TransactionDTO getTransactionById(int transactionId) {
        String sql = "SELECT * FROM transactions WHERE txn_id = ?";
        TransactionDTO transaction = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, transactionId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                transaction = new TransactionDTO(
                    rs.getInt("txn_id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date")
                );
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transaction;
    }
}