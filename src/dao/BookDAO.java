package dao;

import dto.BookDTO;
import java.util.List;

public interface BookDAO {
    // CRUD operations
    boolean addBook(BookDTO book);
    BookDTO getBookById(int bookId);
    List<BookDTO> getAllBooks();
    boolean updateBook(BookDTO book);
    boolean deleteBook(int bookId);
    
    // Additional operations
    boolean updateAvailability(int bookId, boolean available);
    List<BookDTO> getAvailableBooks();
}