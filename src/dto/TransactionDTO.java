package dto;

import java.sql.Date;

public class TransactionDTO {
    private int txnId;
    private int bookId;
    private int memberId;
    private Date issueDate;
    private Date returnDate;
    
    // Default constructor
    public TransactionDTO() {}
    
    // Constructor for issuing book
    public TransactionDTO(int bookId, int memberId, Date issueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
    }
    
    // Full constructor
    public TransactionDTO(int txnId, int bookId, int memberId, Date issueDate, Date returnDate) {
        this.txnId = txnId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }
    
    // Getters and Setters
    public int getTxnId() {
        return txnId;
    }
    
    public void setTxnId(int txnId) {
        this.txnId = txnId;
    }
    
    public int getBookId() {
        return bookId;
    }
    
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    
    public int getMemberId() {
        return memberId;
    }
    
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    public Date getIssueDate() {
        return issueDate;
    }
    
    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }
    
    public Date getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
    
    @Override
    public String toString() {
        return String.format("Transaction ID: %d | Book ID: %d | Member ID: %d | Issue Date: %s | Return Date: %s",
            txnId, bookId, memberId, issueDate, returnDate != null ? returnDate.toString() : "Not Returned");
    }
}