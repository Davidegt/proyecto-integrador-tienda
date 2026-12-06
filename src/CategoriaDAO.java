import java.sql.*;

public class CategoriaDAO {
    
    // CREATE
    public void crear (String nombre, String descripcion) throws SQLException {
        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.executeUpdate();
            }
    }

    // READ
    public void listar() throws SQLException {
        String sql = "SELECT id_categoria, nombre, descripcion FROM categoria ORDER BY id_categoria";
        try (Connection c = ConexionDB.obtener();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-5s %-20s %s%n", "ID", "NOMBRE", "DESCRIPCIÓN");
            while (rs.next()) {
                System.out.printf("%-5d %-20s %s%n",
                    rs.getInt("id_categoria"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"));
            }
        }
    }

    // UPDATE
    public boolean actualizar(int id, String nombre, String descripcion) throws SQLException {
        String sql = "UPDATE categoria SET nombre = ?, descripcion = ? WHERE id_categoria = ?";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";
        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}