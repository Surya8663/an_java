package dao;

import dto.MemberDTO;
import java.util.List;

public interface MemberDAO {
    // CRUD operations
    boolean addMember(MemberDTO member);
    MemberDTO getMemberById(int memberId);
    MemberDTO getMemberByEmail(String email);
    List<MemberDTO> getAllMembers();
    boolean updateMember(MemberDTO member);
    boolean deleteMember(int memberId);
    
    // Validation
    boolean emailExists(String email);
}