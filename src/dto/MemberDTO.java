package dto;

public class MemberDTO {
    private int memberId;
    private String name;
    private String email;
    
    // Default constructor
    public MemberDTO() {}
    
    // Constructor without ID
    public MemberDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // Full constructor
    public MemberDTO(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }
    
    // Getters and Setters
    public int getMemberId() {
        return memberId;
    }
    
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return String.format("Member ID: %d | Name: %s | Email: %s", 
            memberId, name, email);
    }
}