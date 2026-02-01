package service;

import dao.BookDAO;
import dao.BookDAOImpl;
import dao.MemberDAO;
import dao.MemberDAOImpl;
import dao.TransactionDAO;
import dao.TransactionDAOImpl;
import dto.TransactionDTO;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class TransactionService {
    private TransactionDAO transactionDAO;
    private BookDAO bookDAO;
    private MemberDAO memberDAO;
    
    public TransactionService() {
        this.transactionDAO = new TransactionDAOImpl();
        this.bookDAO = new BookDAOImpl();
        this.memberDAO = new MemberDAOImpl();
    }
    
    public boolean issueBook(int bookId, int memberId) {
        // Validation
        if (bookId <= 0) {
            System.out.println("Error: Invalid Book ID!");
            return false;
        }
        if (memberId <= 0) {
            System.out.println("Error: Invalid Member ID!");
            return false;
        }
        
        // Check if book exists and is available
        var book = bookDAO.getBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book not found!");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Book is not available!");
            return false;
        }
        
        // Check if member exists
        var member = memberDAO.getMemberById(memberId);
        if (member == null) {
            System.out.println("Error: Member not found!");
            return false;
        }
        
        // Check if member has already issued 3 books (business rule)
        List<TransactionDTO> activeTransactions = transactionDAO.getActiveTransactionsByMember(memberId);
        if (activeTransactions.size() >= 3) {
            System.out.println("Error: Member cannot issue more than 3 books!");
            return false;
        }
        
        // Create transaction
        TransactionDTO transaction = new TransactionDTO(
            bookId, 
            memberId, 
            Date.valueOf(LocalDate.now())
        );
        
        boolean transactionSuccess = transactionDAO.issueBook(transaction);
        if (transactionSuccess) {
            // Update book availability
            bookDAO.updateAvailability(bookId, false);
            System.out.println("Book issued successfully!");
            return true;
        }
        
        return false;
    }
    
    public boolean returnBook(int transactionId) {
        if (transactionId <= 0) {
            System.out.println("Error: Invalid Transaction ID!");
            return false;
        }
        
        // Get transaction details
        TransactionDTO transaction = transactionDAO.getTransactionById(transactionId);
        if (transaction == null) {
            System.out.println("Error: Transaction not found!");
            return false;
        }
        
        if (transaction.getReturnDate() != null) {
            System.out.println("Error: Book already returned!");
            return false;
        }
        
        boolean returnSuccess = transactionDAO.returnBook(transactionId);
        if (returnSuccess) {
            // Update book availability
            bookDAO.updateAvailability(transaction.getBookId(), true);
            System.out.println("Book returned successfully!");
            return true;
        }
        
        return false;
    }
    
    public List<TransactionDTO> getAllTransactions() {
        return transactionDAO.getAllTransactions();
    }
    
    public List<TransactionDTO> getActiveTransactions() {
        return transactionDAO.getActiveTransactions();
    }
    
    public List<TransactionDTO> getMemberTransactions(int memberId) {
        if (memberId <= 0) {
            System.out.println("Error: Invalid Member ID!");
            return null;
        }
        return transactionDAO.getTransactionsByMember(memberId);
    }
    
    public List<TransactionDTO> getActiveMemberTransactions(int memberId) {
        if (memberId <= 0) {
            System.out.println("Error: Invalid Member ID!");
            return null;
        }
        return transactionDAO.getActiveTransactionsByMember(memberId);
    }
}