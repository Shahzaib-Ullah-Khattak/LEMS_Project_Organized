import java.sql.*;

class RequestHistoryDatabase {

    // Save request action history
    static void addHistory(int requestId,
                           String action,
                           String reason,
                           String performedBy) {

        String sql = "INSERT INTO request_history " +
                     "(request_id, action, reason, performed_by) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, requestId);
            ps.setString(2, action);
            ps.setString(3, reason);
            ps.setString(4, performedBy);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Request history database error: " + e.getMessage());
        }
    }
}
