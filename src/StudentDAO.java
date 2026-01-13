import java.sql.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    public void addStudent(Student s) {
        try {
            String sql = "INSERT INTO students(name,email,course) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setString(3, s.course);
            ps.executeUpdate();
            System.out.println("Student Added Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewStudents() {
        try {
            String sql = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("course")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(Student s) {
        try {
            String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setString(3, s.course);
            ps.setInt(4, s.id);
            ps.executeUpdate();
            System.out.println("Student Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        try {
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
