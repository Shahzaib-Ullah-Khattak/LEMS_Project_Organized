import java.sql.*;

class BorrowRequestDatabase {

    // Save a new borrowing request
    static void addRequest(BorrowRequest request) {
        String sql = "INSERT INTO borrow_requests " +
            "(request_id, student_id, equipment_id, priority, status) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, request.requestId);
            ps.setString(2, request.student.id);
            ps.setInt(3, request.equipment.id);
            ps.setInt(4, request.priority);
            ps.setString(5, request.status);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Borrow request database error: " + e.getMessage());
        }
    }

    // Change request status when Assistant approves, rejects or issues it
    static void updateStatus(int requestId, String status) {
        String sql = "UPDATE borrow_requests SET status=? WHERE request_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, requestId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Request status update error: " + e.getMessage());
        }
    }

    // Load requests into Student linked lists and Request Heap
    static int loadRequests(StudentBST studentTree,
                             EquipmentAVL equipmentTree,
                             RequestHeap requestHeap) {

        int highestRequestId = 1000;
        String sql = "SELECT request_id, student_id, equipment_id, priority, status " +
                     "FROM borrow_requests ORDER BY request_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int requestId = rs.getInt("request_id");
                String studentId = rs.getString("student_id");
                int equipmentId = rs.getInt("equipment_id");

                Student student = studentTree.search(studentId);
                Equipment equipment = equipmentTree.searchByID(equipmentId);

                if (student != null && equipment != null) {
                    BorrowRequest request = new BorrowRequest(
                        requestId,
                        rs.getInt("priority"),
                        student,
                        equipment
                    );

                    request.status = rs.getString("status");
                    student.requests.add(request);
                    requestHeap.insert(request);

                    if (requestId > highestRequestId) {
                        highestRequestId = requestId;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not load borrowing requests: " + e.getMessage());
        }

        return highestRequestId;
    }
}
