package dao;

import dto.TransactionDTO;
import java.util.List;

public interface TransactionDAO {
    // CRUD operations
    boolean issueBook(TransactionDTO transaction);
    boolean returnBook(int transactionId);
    
    // Query operations
    List<TransactionDTO> getAllTransactions();
    List<TransactionDTO> getActiveTransactions();
    List<TransactionDTO> getTransactionsByMember(int memberId);
    List<TransactionDTO> getActiveTransactionsByMember(int memberId);
    TransactionDTO getTransactionById(int transactionId);
}