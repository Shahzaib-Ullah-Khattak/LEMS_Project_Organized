import java.sql.*;

class EquipmentDatabase { // complete....

    // Save equipment added by Admin
    static void addEquipment(Equipment equipment) {
        String sql = "INSERT INTO equipment " +
            "(equipment_id, name, category, total_quantity, available_quantity, " +
            "equipment_condition, location, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, equipment.id);
            ps.setString(2, equipment.name);
            ps.setString(3, equipment.category);
            ps.setInt(4, equipment.totalQuantity);
            ps.setInt(5, equipment.availableQuantity);
            ps.setString(6, equipment.condition);
            ps.setString(7, equipment.location);
            ps.setString(8, equipment.description);
            ps.executeUpdate();

            System.out.println("Equipment saved in database.");

        } catch (SQLException e) {
            System.out.println("Equipment database error: " + e.getMessage());
        }
    }

    // Update equipment after Admin edits it or Assistant issues it
    static void updateEquipment(Equipment equipment) {
        String sql = "UPDATE equipment SET name=?, category=?, total_quantity=?, " +
            "available_quantity=?, equipment_condition=?, location=?, description=? " +
            "WHERE equipment_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, equipment.name);
            ps.setString(2, equipment.category);
            ps.setInt(3, equipment.totalQuantity);
            ps.setInt(4, equipment.availableQuantity);
            ps.setString(5, equipment.condition);
            ps.setString(6, equipment.location);
            ps.setString(7, equipment.description);
            ps.setInt(8, equipment.id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Equipment update error: " + e.getMessage());
        }
    }

    // Load equipment from MySQL into the existing AVL tree
    static int loadEquipment(EquipmentAVL equipmentTree) {
        int count = 0;
        String sql = "SELECT * FROM equipment";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Equipment equipment = new Equipment(
                    rs.getInt("equipment_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getInt("total_quantity"),
                    rs.getInt("available_quantity"),
                    rs.getString("equipment_condition"),
                    rs.getString("location"),
                    rs.getString("description")
                );

                equipmentTree.insert(equipment);
                count++;
            }

        } catch (SQLException e) {
            System.out.println("Could not load equipment: " + e.getMessage());
        }

        return count;
    }
}
