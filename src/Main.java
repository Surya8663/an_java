import service.BookService;
import service.MemberService;
import service.TransactionService;
import dto.BookDTO;
import dto.MemberDTO;
import dto.TransactionDTO;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static BookService bookService = new BookService();
    private static MemberService memberService = new MemberService();
    private static TransactionService transactionService = new TransactionService();
    
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        
        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    bookManagement();
                    break;
                case 2:
                    memberManagement();
                    break;
                case 3:
                    transactionManagement();
                    break;
                case 4:
                    System.out.println("Thank you for using Library Management System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Transaction Management");
        System.out.println("4. Exit");
        System.out.println("=====================");
    }
    
    private static void bookManagement() {
        while (true) {
            System.out.println("\n===== BOOK MANAGEMENT =====");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. View Available Books");
            System.out.println("4. View Book by ID");
            System.out.println("5. Update Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Back to Main Menu");
            System.out.println("===========================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    viewAvailableBooks();
                    break;
                case 4:
                    viewBookById();
                    break;
                case 5:
                    updateBook();
                    break;
                case 6:
                    deleteBook();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void memberManagement() {
        while (true) {
            System.out.println("\n===== MEMBER MANAGEMENT =====");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. View Member by ID");
            System.out.println("4. View Member by Email");
            System.out.println("5. Update Member");
            System.out.println("6. Delete Member");
            System.out.println("7. Back to Main Menu");
            System.out.println("=============================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    viewAllMembers();
                    break;
                case 3:
                    viewMemberById();
                    break;
                case 4:
                    viewMemberByEmail();
                    break;
                case 5:
                    updateMember();
                    break;
                case 6:
                    deleteMember();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void transactionManagement() {
        while (true) {
            System.out.println("\n===== TRANSACTION MANAGEMENT =====");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Active Transactions");
            System.out.println("5. View Member Transactions");
            System.out.println("6. Back to Main Menu");
            System.out.println("==================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    issueBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    viewAllTransactions();
                    break;
                case 4:
                    viewActiveTransactions();
                    break;
                case 5:
                    viewMemberTransactions();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        
        if (bookService.addBook(title, author)) {
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Failed to add book!");
        }
    }
    
    private static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        List<BookDTO> books = bookService.getAllBooks();
        
        if (books.isEmpty()) {
            System.out.println("No books found!");
        } else {
            for (BookDTO book : books) {
                System.out.println(book);
            }
        }
    }
    
    private static void viewAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        List<BookDTO> books = bookService.getAvailableBooks();
        
        if (books.isEmpty()) {
            System.out.println("No available books found!");
        } else {
            for (BookDTO book : books) {
                System.out.println(book);
            }
        }
    }
    
    private static void viewBookById() {
        int bookId = getIntInput("Enter Book ID: ");
        BookDTO book = bookService.getBookById(bookId);
        
        if (book != null) {
            System.out.println("\nBook Details:");
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }
    
    private static void updateBook() {
        System.out.println("\n--- Update Book ---");
        int bookId = getIntInput("Enter Book ID to update: ");
        
        BookDTO book = bookService.getBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        System.out.println("Current details: " + book);
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter new title (press enter to keep current): ");
        String title = scanner.nextLine();
        if (title.isEmpty()) {
            title = book.getTitle();
        }
        
        System.out.print("Enter new author (press enter to keep current): ");
        String author = scanner.nextLine();
        if (author.isEmpty()) {
            author = book.getAuthor();
        }
        
        System.out.print("Is book available? (true/false, press enter to keep current): ");
        String availableInput = scanner.nextLine();
        boolean available;
        if (availableInput.isEmpty()) {
            available = book.isAvailable();
        } else {
            available = Boolean.parseBoolean(availableInput);
        }
        
        if (bookService.updateBook(bookId, title, author, available)) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Failed to update book!");
        }
    }
    
    private static void deleteBook() {
        System.out.println("\n--- Delete Book ---");
        int bookId = getIntInput("Enter Book ID to delete: ");
        
        System.out.print("Are you sure? (yes/no): ");
        scanner.nextLine(); // Consume newline
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            if (bookService.deleteBook(bookId)) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Failed to delete book!");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void addMember() {
        System.out.println("\n--- Add New Member ---");
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter member name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        if (memberService.addMember(name, email)) {
            System.out.println("Member added successfully!");
        } else {
            System.out.println("Failed to add member!");
        }
    }
    
    private static void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        List<MemberDTO> members = memberService.getAllMembers();
        
        if (members.isEmpty()) {
            System.out.println("No members found!");
        } else {
            for (MemberDTO member : members) {
                System.out.println(member);
            }
        }
    }
    
    private static void viewMemberById() {
        int memberId = getIntInput("Enter Member ID: ");
        MemberDTO member = memberService.getMemberById(memberId);
        
        if (member != null) {
            System.out.println("\nMember Details:");
            System.out.println(member);
        } else {
            System.out.println("Member not found!");
        }
    }
    
    private static void viewMemberByEmail() {
        System.out.print("\nEnter email: ");
        scanner.nextLine(); // Consume newline
        String email = scanner.nextLine();
        
        MemberDTO member = memberService.getMemberByEmail(email);
        if (member != null) {
            System.out.println("\nMember Details:");
            System.out.println(member);
        } else {
            System.out.println("Member not found!");
        }
    }
    
    private static void updateMember() {
        System.out.println("\n--- Update Member ---");
        int memberId = getIntInput("Enter Member ID to update: ");
        
        MemberDTO member = memberService.getMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        System.out.println("Current details: " + member);
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter new name (press enter to keep current): ");
        String name = scanner.nextLine();
        if (name.isEmpty()) {
            name = member.getName();
        }
        
        System.out.print("Enter new email (press enter to keep current): ");
        String email = scanner.nextLine();
        if (email.isEmpty()) {
            email = member.getEmail();
        }
        
        if (memberService.updateMember(memberId, name, email)) {
            System.out.println("Member updated successfully!");
        } else {
            System.out.println("Failed to update member!");
        }
    }
    
    private static void deleteMember() {
        System.out.println("\n--- Delete Member ---");
        int memberId = getIntInput("Enter Member ID to delete: ");
        
        System.out.print("Are you sure? (yes/no): ");
        scanner.nextLine(); // Consume newline
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            if (memberService.deleteMember(memberId)) {
                System.out.println("Member deleted successfully!");
            } else {
                System.out.println("Failed to delete member!");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        int bookId = getIntInput("Enter Book ID: ");
        int memberId = getIntInput("Enter Member ID: ");
        
        if (transactionService.issueBook(bookId, memberId)) {
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Failed to issue book!");
        }
    }
    
    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        int transactionId = getIntInput("Enter Transaction ID: ");
        
        if (transactionService.returnBook(transactionId)) {
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Failed to return book!");
        }
    }
    
    private static void viewAllTransactions() {
        System.out.println("\n--- All Transactions ---");
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
        } else {
            for (TransactionDTO transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
    
    private static void viewActiveTransactions() {
        System.out.println("\n--- Active Transactions ---");
        List<TransactionDTO> transactions = transactionService.getActiveTransactions();
        
        if (transactions.isEmpty()) {
            System.out.println("No active transactions found!");
        } else {
            for (TransactionDTO transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
    
    private static void viewMemberTransactions() {
        System.out.println("\n--- Member Transactions ---");
        int memberId = getIntInput("Enter Member ID: ");
        
        List<TransactionDTO> transactions = transactionService.getMemberTransactions(memberId);
        
        if (transactions == null || transactions.isEmpty()) {
            System.out.println("No transactions found for this member!");
        } else {
            System.out.println("\nTransactions for Member ID: " + memberId);
            for (TransactionDTO transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
}