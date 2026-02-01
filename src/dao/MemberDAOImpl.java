package dao;

import dto.MemberDTO;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAOImpl implements MemberDAO {
    
    @Override
    public boolean addMember(MemberDTO member) {
        String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getEmail());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public MemberDTO getMemberById(int memberId) {
        String sql = "SELECT * FROM members WHERE member_id = ?";
        MemberDTO member = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                member = new MemberDTO(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return member;
    }
    
    @Override
    public MemberDTO getMemberByEmail(String email) {
        String sql = "SELECT * FROM members WHERE email = ?";
        MemberDTO member = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                member = new MemberDTO(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return member;
    }
    
    @Override
    public List<MemberDTO> getAllMembers() {
        String sql = "SELECT * FROM members";
        List<MemberDTO> members = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                MemberDTO member = new MemberDTO(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
                members.add(member);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return members;
    }
    
    @Override
    public boolean updateMember(MemberDTO member) {
        String sql = "UPDATE members SET name = ?, email = ? WHERE member_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getEmail());
            pstmt.setInt(3, member.getMemberId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteMember(int memberId) {
        String sql = "DELETE FROM members WHERE member_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM members WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}