
import java.sql.*;

public class SupplierDAO {

    public void addSupplier(int id, String name, String contact) {
        String q = "INSERT INTO suppliers VALUES (?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.setString(2, name);
            p.setString(3, contact);
            p.executeUpdate();
            System.out.println("Added");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
