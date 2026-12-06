import java.sql.*;

public class ProductoDAO {
    
    // CREATE
    public void crear(String nombre, double precio, int existencias,
                      int stockMinimo, int idCategoria) throws SQLException {
        String sql = "INSERT INTO producto (nombre, precio, existencias, stock_minimo, id_categoria) " 
        + "VALUES (?, ?, ?, ?, ?)";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, existencias);
            ps.setInt(4, stockMinimo);
            ps.setInt(5, idCategoria);
            ps.executeUpdate();
        }
    }

    // READ con JOIN: combina producto y categoria
    public void listarConCategoria() throws SQLException {
        String sql = "SELECT p.id_producto, p.nombre AS producto, p.precio, " 
                   + "p.existencias, p.stock_minimo, c.nombre AS categoria " 
                   + "FROM producto p " 
                   + "INNER JOIN categoria c ON p.id_categoria = c.id_categoria " 
                   + "ORDER BY p.id_producto";
        try (Connection c = ConexionDB.obtener();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-5s %-25s %-9s %-12s %-7s %s%n",
                "ID", "PRODUCTO", "PRECIO", "EXISTENCIAS", "MÍN.", "CATEGORÍA");
            while (rs.next()) {
                System.out.printf("%-5d %-25s %-9.2f %-12d %-7d %s%n",
                    rs.getInt("id_producto"),
                    rs.getString("producto"),
                    rs.getDouble("precio"),
                    rs.getInt("existencias"),
                    rs.getInt("stock_minimo"),
                    rs.getString("categoria"));
            }
        }
    }

    // UPDATE
    public boolean actualizar(int id, String nombre, double precio, int existencias,
                              int stockMinimo, int idCategoria) throws SQLException {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, existencias = ?, " 
                   + "stock_minimo = ?, id_categoria = ? WHERE id_producto = ?";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, existencias);
            ps.setInt(4, stockMinimo);
            ps.setInt(5, idCategoria);
            ps.setInt(6, id);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}