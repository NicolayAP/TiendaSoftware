import java.util.*;

public class AppConsola {

    // Definimos roles y permisos
    private static final Map<String, List<String>> permisos = new HashMap<>();
    private static final List<String> productos = new ArrayList<>();

    static {
        permisos.put("admin", Arrays.asList("crear", "leer", "actualizar", "eliminar"));
        permisos.put("vendedor", Arrays.asList("leer", "vender"));
        permisos.put("cliente", Arrays.asList("leer"));

        // Productos iniciales
        productos.add("Laptop");
        productos.add("Mouse");
        productos.add("Teclado");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Simulamos que ya está logueado y tiene rol
        System.out.print("Ingrese su rol (admin, vendedor, cliente): ");
        String rol = scanner.nextLine().toLowerCase();

        if (!permisos.containsKey(rol)) {
            System.out.println("Rol no válido, acceso denegado.");
            return;
        }

        System.out.println("Bienvenido, su rol es: " + rol);
        mostrarOpciones(rol);

        while (true) {
            System.out.print("\nIngrese una acción (o 'salir'): ");
            String accion = scanner.nextLine().toLowerCase();

            if (accion.equals("salir")) {
                System.out.println("👋 Cerrando sesión...");
                break;
            }

            if (puedeEjecutar(rol, accion)) {
                ejecutarAccion(scanner, rol, accion);
            } else {
                System.out.println("No tiene permisos para realizar la acción: " + accion);
            }
        }
    }

    private static void mostrarOpciones(String rol) {
        System.out.println("Permisos disponibles:");
        for (String permiso : permisos.get(rol)) {
            System.out.println(" - " + permiso);
        }
    }

    private static boolean puedeEjecutar(String rol, String accion) {
        return permisos.get(rol).contains(accion);
    }

    private static void ejecutarAccion(Scanner scanner, String rol, String accion) {
        switch (accion) {
            case "crear":
                System.out.print("Ingrese nombre del nuevo producto: ");
                String nuevo = scanner.nextLine();
                productos.add(nuevo);
                System.out.println("Producto '" + nuevo + "' creado correctamente.");
                break;

            case "leer":
                System.out.println("Lista de productos:");
                for (int i = 0; i < productos.size(); i++) {
                    System.out.println((i + 1) + ". " + productos.get(i));
                }
                break;

            case "actualizar":
                System.out.print("Ingrese número del producto a actualizar: ");
                int posAct = Integer.parseInt(scanner.nextLine()) - 1;
                if (posAct >= 0 && posAct < productos.size()) {
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();
                    productos.set(posAct, nuevoNombre);
                    System.out.println("Producto actualizado a: " + nuevoNombre);
                } else {
                    System.out.println("Producto no encontrado.");
                }
                break;

            case "eliminar":
                System.out.print("Ingrese número del producto a eliminar: ");
                int posElim = Integer.parseInt(scanner.nextLine()) - 1;
                if (posElim >= 0 && posElim < productos.size()) {
                    String eliminado = productos.remove(posElim);
                    System.out.println("Producto eliminado: " + eliminado);
                } else {
                    System.out.println("Producto no encontrado.");
                }
                break;

            case "vender":
                System.out.print("Ingrese número del producto a vender: ");
                int posVen = Integer.parseInt(scanner.nextLine()) - 1;
                if (posVen >= 0 && posVen < productos.size()) {
                    String vendido = productos.get(posVen);
                    System.out.println("Producto vendido: " + vendido);
                } else {
                    System.out.println("Producto no encontrado.");
                }
                break;

            default:
                System.out.println("Acción no reconocida.");
        }
    }
}


