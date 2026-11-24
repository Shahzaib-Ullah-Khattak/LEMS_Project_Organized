import java.sql.*;

class PenaltyDatabase {

    // Save a penalty when a penalty is created by the Assistant
    static void addPenalty(String studentId, double amount, String reason) {
        String sql = "INSERT INTO penalties(student_id, amount, reason, status) " +
                     "VALUES (?, ?, ?, 'PENDING')";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setDouble(2, amount);
            ps.setString(3, reason);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Penalty database error: " + e.getMessage());
        }
    }

    // Load penalties into each student's existing PenaltyList
    static void loadPenalties(StudentBST studentTree) {
        String sql = "SELECT student_id, amount, reason FROM penalties";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student student = studentTree.search(rs.getString("student_id"));

                if (student != null) {
                    student.penalties.add(
                        rs.getDouble("amount"),
                        rs.getString("reason")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not load penalties: " + e.getMessage());
        }
    }
}
