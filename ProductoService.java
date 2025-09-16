import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class ProductoService {

    private List<Producto> productos = new ArrayList<>();
    private int nextId = 1;

    public void crearProducto(String nombre, double precio) {
        productos.add(new Producto(nextId++, nombre, precio));
        System.out.println("Producto creado.");
    }

    public List<Producto> listarProductos() {
        return productos;
    }

    public void actualizarProducto(int id, String nuevoNombre, double nuevoPrecio) {
        Optional<Producto> prod = productos.stream().filter(p -> p.getId() == id).findFirst();
        prod.ifPresent(p -> {
            p.setNombre(nuevoNombre);
            p.setPrecio(nuevoPrecio);
            System.out.println("Producto actualizado.");
        });
    }

    public void eliminarProducto(int id) {
        productos.removeIf(p -> p.getId() == id);
        System.out.println("Producto eliminado.");
    }

    public void venderProducto(int id) {
        productos.removeIf(p -> p.getId() == id);
        System.out.println("Producto vendido.");
    }
}


