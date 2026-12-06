import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

public class Main {
    static final Scanner sc = new Scanner(System.in);
    static final CategoriaDAO categorias = new CategoriaDAO();
    static final ProductoDAO productos = new ProductoDAO();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n===== TIENDA: INVENTARIO Y VENTAS =====");
            System.out.println("1. Crear categoría");
            System.out.println("2. Listar categorías");
            System.out.println("3. Actualizar categoría");
            System.out.println("4. Eliminar categoría");
            System.out.println("5. Crear producto");
            System.out.println("6. Listar productos con su categoría (JOIN)");
            System.out.println("7. Actualizar producto");
            System.out.println("8. Eliminar producto");
            System.out.println("0. Salir");
            op = leerInt("Opción: ");
            try {
                switch (op) {
                    case 1 -> {
                        categorias.crear(leerTexto("Nombre: "), leerTexto("Descripción: "));
                        System.out.println("Categoría creada.");
                    }
                    case 2 -> categorias.listar();
                    case 3 -> System.out.println(categorias.actualizar(
                            leerInt("ID: "), leerTexto("Nuevo nombre: "),
                            leerTexto("Nueva descripción: "))
                            ? "Categoría actualizada." : "No existe ese ID.");
                    case 4 -> System.out.println(categorias.eliminar(leerInt("ID: "))
                            ? "Categoría eliminada." : "No existe ese ID.");
                    case 5 -> {
                        categorias.listar();
                        productos.crear(leerTexto("Nombre: "), leerDouble("Precio: "),
                                leerInt("Existencias: "), leerInt("Stock mínimo: "),
                                leerInt("ID de categoría: "));
                        System.out.println("Producto creado.");
                    }
                    case 6 -> productos.listarConCategoria();
                    case 7 -> System.out.println(productos.actualizar(
                            leerInt("ID del producto: "), leerTexto("Nombre: "),
                            leerDouble("Precio: "), leerInt("Existencias: "),
                            leerInt("Stock mínimo: "), leerInt("ID de categoría: "))
                            ? "Producto actualizado." : "No existe ese ID.");
                    case 8 -> System.out.println(productos.eliminar(leerInt("ID: "))
                            ? "Producto eliminado." : "No existe ese ID.");
                    case 0 -> System.out.println("Hasta luego.");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (SQLIntegrityConstraintViolationException e) {
                // Se activa al violar una llave foránea, un UNIQUE o un CHECK
                System.out.println("No se pudo completar: viola una regla de integridad.");
                System.out.println("Detalle: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (op != 0);
    }

    static String leerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static int leerInt(String msg) {
        while (true) {
            try { return Integer.parseInt(leerTexto(msg)); }
            catch (NumberFormatException e) { System.out.println("Escribe un número entero."); }
        }
    }

    static double leerDouble(String msg) {
        while (true) {
            try { return Double.parseDouble(leerTexto(msg)); }
            catch (NumberFormatException e) { System.out.println("Escribe un número válido."); }
        }
    }
}