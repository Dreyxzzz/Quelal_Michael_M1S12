import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // IA: arreglo polimorfico de la superclase para guardar las 3 subclases
        Producto[] inventario = new Producto[4];
        inventario[0] = new Alimento("A01", "Arroz", 20, LocalDate.of(2027, 5, 10));
        inventario[1] = new Alimento("A02", "Leche", 10, LocalDate.of(2025, 1, 15));
        inventario[2] = new ProductoAseo("S01", "Cloro", 8, true);
        inventario[3] = new RopaAbrigo("R01", "Chompa", 15, "M");

        for (int i = 0; i < inventario.length; i++) {
            System.out.println(inventario[i]);
            System.out.println(inventario[i].obtenerDetalleEntrega());
        }

        try {
            inventario[0].despachar(5);
            System.out.println("Normal OK, stock arroz: " + inventario[0].getCantidad());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            inventario[2].despachar(8);
            System.out.println("Limite OK, stock cloro: " + inventario[2].getCantidad());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // IA: captura de excepcion lanzada desde el metodo sobrescrito en Alimento
        try {
            inventario[1].despachar(2);
        } catch (Exception e) {
            System.out.println("Erroneo bloqueado: " + e.getMessage());
        }
    }
}