import java.sql.*;

public class StudentDAO {
    public void addStudent(Student s) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment());
            ps.setString(4, s.getEmail());
            ps.executeUpdate();
            System.out.println("✅ Student Added");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void viewStudents() {
        try (Connection con = DBConnection.getConnection()) {
            String q = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);
            System.out.println("roll_no | name | department | email");
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | " +
                    rs.getString(4)
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateStudent(Student s) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "UPDATE students SET name=?, department=?, email=? WHERE roll_no=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getRollNo());
            ps.executeUpdate();
            System.out.println("✅ Student Updated");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void deleteStudent(int rollNo) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "DELETE FROM students WHERE roll_no=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, rollNo);
            ps.executeUpdate();
            System.out.println("✅ Student Deleted");
        } catch (Exception e) { e.printStackTrace(); }
    }
}