package src.models;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class ProductModel {
    private List<String> products = new ArrayList<>();
    private Map<String, List<String>> permissions = new HashMap<>();

    public ProductModel() {
        // productos iniciales
        products.add("Laptop");
        products.add("Mouse");
        products.add("Teclado");

        // cargar permisos desde archivo externo
        loadPermissions("permissions.json");
    }

    private void loadPermissions(String fileName) {
        try {
            String json = Files.readString(Paths.get(fileName)).trim();

            // quitar llaves externas { }
            json = json.substring(1, json.length() - 1).trim();

            // separar por roles
            String[] roles = json.split("],");
            for (String roleEntry : roles) {
                roleEntry = roleEntry.replace("[", "").replace("]", "").trim();

                String[] parts = roleEntry.split(":", 2);
                if (parts.length < 2) continue;

                String role = parts[0].replace("\"", "").trim();
                String[] actions = parts[1].replace("\"", "").split(",");

                List<String> perms = new ArrayList<>();
                for (String action : actions) {
                    String clean = action.trim();
                    if (!clean.isEmpty()) perms.add(clean);
                }
                permissions.put(role, perms);
            }
        } catch (IOException e) {
            System.out.println("⚠️ No se pudo leer el archivo permissions.json");
            e.printStackTrace();
        }
    }

    // ----- CRUD -----
    public List<String> getProducts() {
        return products;
    }

    public void addProduct(String name) {
        products.add(name);
    }

    public void updateProduct(int index, String newName) {
        if (index >= 0 && index < products.size()) {
            products.set(index, newName);
        }
    }

    public void deleteProduct(int index) {
        if (index >= 0 && index < products.size()) {
            products.remove(index);
        }
    }

    // ----- permisos -----
    public boolean hasAccess(String role, String action) {
        return permissions.containsKey(role) && permissions.get(role).contains(action);
    }

    public List<String> getPermissions(String role) {
        return permissions.getOrDefault(role, Collections.emptyList());
    }

    public boolean isValidRole(String role) {
        return permissions.containsKey(role);
    }
}
