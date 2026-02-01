package dto;

public class BookDTO {
    private int bookId;
    private String title;
    private String author;
    private boolean available;
    
    // Default constructor
    public BookDTO() {}
    
    // Constructor without ID (for insert operations)
    public BookDTO(String title, String author, boolean available) {
        this.title = title;
        this.author = author;
        this.available = available;
    }
    
    // Full constructor
    public BookDTO(int bookId, String title, String author, boolean available) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = available;
    }
    
    // Getters and Setters
    public int getBookId() {
        return bookId;
    }
    
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    @Override
    public String toString() {
        return String.format("Book ID: %d | Title: %s | Author: %s | Available: %s", 
            bookId, title, author, available ? "Yes" : "No");
    }
}