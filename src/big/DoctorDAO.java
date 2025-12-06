package big;

import big.model.Doctor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    // 添加医生
    public boolean addDoctor(Doctor doctor) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO doctor (doc_id, doc_name, doc_sex, doc_age, doc_professional, doc_address, doc_telephone) VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, doctor.getDocId());
            pstmt.setString(2, doctor.getDocName());
            pstmt.setString(3, doctor.getDocSex());
            pstmt.setInt(4, doctor.getDocAge());
            pstmt.setString(5, doctor.getDocProfessional());
            pstmt.setString(6, doctor.getDocAddress());
            pstmt.setString(7, doctor.getDocTelephone());

            int result = pstmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 查询所有医生
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT * FROM doctor";
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Doctor doctor = new Doctor(
                        rs.getString("doc_id"),
                        rs.getString("doc_name"),
                        rs.getString("doc_sex"),
                        rs.getInt("doc_age"),
                        rs.getString("doc_professional"),
                        rs.getString("doc_address"),
                        rs.getString("doc_telephone")
                );
                doctors.add(doctor);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return doctors;
    }

    // 更新医生信息
    public boolean updateDoctor(Doctor doctor) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE doctor SET doc_name=?, doc_sex=?, doc_age=?, doc_professional=?, doc_address=?, doc_telephone=? WHERE doc_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, doctor.getDocName());
            pstmt.setString(2, doctor.getDocSex());
            pstmt.setInt(3, doctor.getDocAge());
            pstmt.setString(4, doctor.getDocProfessional());
            pstmt.setString(5, doctor.getDocAddress());
            pstmt.setString(6, doctor.getDocTelephone());
            pstmt.setString(7, doctor.getDocId());

            int result = pstmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 删除医生
    public boolean deleteDoctor(String docId) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM doctor WHERE doc_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, docId);

            int result = pstmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 根据ID查询医生
    public Doctor getDoctorById(String docId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Doctor doctor = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM doctor WHERE doc_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, docId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                doctor = new Doctor(
                        rs.getString("doc_id"),
                        rs.getString("doc_name"),
                        rs.getString("doc_sex"),
                        rs.getInt("doc_age"),
                        rs.getString("doc_professional"),
                        rs.getString("doc_address"),
                        rs.getString("doc_telephone")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }

        return doctor;
    }
}