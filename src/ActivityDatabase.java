import java.sql.*;

class ActivityDatabase {

    // Save Assistant/Admin activity permanently
    static void addActivity(String activity, String performedBy) {
        String sql = "INSERT INTO activity_history(activity, performed_by) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, activity);
            ps.setString(2, performedBy);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Activity database error: " + e.getMessage());
        }
    }

    // Display saved activity history from MySQL
    static void displayActivityHistory() {
        String sql = "SELECT activity, performed_by, activity_date " +
                     "FROM activity_history ORDER BY activity_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== DATABASE ACTIVITY HISTORY =====");

            boolean found = false;
            int number = 1;

            while (rs.next()) {
                found = true;
                System.out.println(number + ". " + rs.getString("activity"));
                System.out.println("   By: " + rs.getString("performed_by"));
                System.out.println("   Date: " + rs.getTimestamp("activity_date"));
                number++;
            }

            if (!found) {
                System.out.println("No activity found in database.");
            }

        } catch (SQLException e) {
            System.out.println("Could not load activity history: " + e.getMessage());
        }
    }
}
