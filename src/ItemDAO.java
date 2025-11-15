
import java.sql.*;

public class ItemDAO {

    public void addItem(Item i) {
        String q = "INSERT INTO items VALUES (?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, i.getId());
            p.setString(2, i.getName());
            p.setString(3, i.getCategory());
            p.setInt(4, i.getSupplierId());
            p.setInt(5, i.getStock());
            p.setDouble(6, i.getPrice());
            p.executeUpdate();
            System.out.println("Added");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void search(String name) {
        String q = "SELECT * FROM items WHERE name LIKE ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, "%" + name + "%");
            ResultSet r = p.executeQuery();
            while (r.next()) {
                System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getInt(5));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStock(int id, int newStock) {
        String q = "UPDATE items SET stock=? WHERE item_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, newStock);
            p.setInt(2, id);
            p.executeUpdate();
            System.out.println("Updated");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteItem(int id) {
        String q = "DELETE FROM items WHERE item_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.executeUpdate();
            System.out.println("Deleted");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void joinItemsSuppliers() {
        String q = "SELECT i.name, s.supplier_name, i.stock FROM items i INNER JOIN suppliers s ON i.supplier_id=s.supplier_id";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(q)) {
            while (r.next()) {
                System.out.println(r.getString(1)+" "+r.getString(2)+" "+r.getInt(3));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void sumStock() {
        String q = "SELECT SUM(stock) FROM items";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(q)) {
            if (r.next()) System.out.println("Total Stock: " + r.getInt(1));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void minMaxStock() {
        String q = "SELECT MIN(stock), MAX(stock) FROM items";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(q)) {
            if (r.next()) System.out.println("Min: "+r.getInt(1)+" Max: "+r.getInt(2));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void groupByCategory() {
        String q = "SELECT category, SUM(stock) FROM items GROUP BY category";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(q)) {
            while (r.next()) {
                System.out.println(r.getString(1)+" "+r.getInt(2));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void orderByPrice() {
        String q = "SELECT * FROM items ORDER BY price";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(q)) {
            while (r.next()) {
                System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getDouble(6));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
