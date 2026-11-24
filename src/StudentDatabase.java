import java.sql.*;

class StudentDatabase {

    // Save a newly registered student into MySQL
    static void addStudent(Student student) {
        String sql = "INSERT INTO students(student_id, name, email, password) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.id);
            ps.setString(2, student.name);
            ps.setString(3, student.email);
            ps.setString(4, student.password);
            ps.executeUpdate();

            System.out.println("Student saved in database.");

        } catch (SQLException e) {
            System.out.println("Student database error: " + e.getMessage());
        }
    }

    // Load students from MySQL into the existing Student BST
    static void loadStudents(StudentBST studentTree) {
        String sql = "SELECT student_id, name, email, password FROM students";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student student = new Student(
                    rs.getString("student_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password")
                );
                studentTree.insert(student);
            }

        } catch (SQLException e) {
            System.out.println("Could not load students: " + e.getMessage());
        }
    }
}
