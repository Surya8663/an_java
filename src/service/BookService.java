package service;

import dao.BookDAO;
import dao.BookDAOImpl;
import dto.BookDTO;
import java.util.List;

public class BookService {
    private BookDAO bookDAO;
    
    public BookService() {
        this.bookDAO = new BookDAOImpl();
    }
    
    public boolean addBook(String title, String author) {
        // Validation
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Error: Title cannot be empty!");
            return false;
        }
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Error: Author cannot be empty!");
            return false;
        }
        
        BookDTO book = new BookDTO(title.trim(), author.trim(), true);
        return bookDAO.addBook(book);
    }
    
    public BookDTO getBookById(int bookId) {
        if (bookId <= 0) {
            System.out.println("Error: Invalid Book ID!");
            return null;
        }
        return bookDAO.getBookById(bookId);
    }
    
    public List<BookDTO> getAllBooks() {
        return bookDAO.getAllBooks();
    }
    
    public List<BookDTO> getAvailableBooks() {
        return bookDAO.getAvailableBooks();
    }
    
    public boolean updateBook(int bookId, String title, String author, boolean available) {
        // Validation
        if (bookId <= 0) {
            System.out.println("Error: Invalid Book ID!");
            return false;
        }
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Error: Title cannot be empty!");
            return false;
        }
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Error: Author cannot be empty!");
            return false;
        }
        
        BookDTO book = new BookDTO(bookId, title.trim(), author.trim(), available);
        return bookDAO.updateBook(book);
    }
    
    public boolean deleteBook(int bookId) {
        if (bookId <= 0) {
            System.out.println("Error: Invalid Book ID!");
            return false;
        }
        return bookDAO.deleteBook(bookId);
    }
    
    public boolean updateBookAvailability(int bookId, boolean available) {
        if (bookId <= 0) {
            System.out.println("Error: Invalid Book ID!");
            return false;
        }
        return bookDAO.updateAvailability(bookId, available);
    }
}