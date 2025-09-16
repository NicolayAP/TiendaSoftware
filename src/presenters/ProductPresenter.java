package src.presenters;
import src.models.ProductModel;
import src.views.ConsoleView;
import java.util.List;

public class ProductPresenter {
    private ProductModel model;
    private ConsoleView view;

    public ProductPresenter(ProductModel model, ConsoleView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        while (true) { 
            String role = view.askRole();

            if (role.equals("salir")) {
                view.showMessage("Saliendo de la aplicación...");
                break;
            }

            if (!model.isValidRole(role)) {
                view.showMessage("Rol inválido. Intente de nuevo.");
                continue;
            }

            List<String> actions = model.getPermissions(role);

            while (true) {
                String action = view.askAction(actions);

                if (action.equals("salir")) {
                    view.showMessage("Cerrando sesión de " + role + "...\n");
                    break; 
                }

                if (!model.hasAccess(role, action)) {
                    view.showMessage("No tiene permiso para realizar esta acción.");
                    continue;
                }

                switch (action) {
                    case "crear":
                        String name = view.askProductName();
                        model.addProduct(name);
                        view.showMessage("Producto agregado.");
                        break;

                    case "actualizar":
                        if (model.getProducts().isEmpty()) {
                            view.showMessage("No hay productos para actualizar.");
                            break;
                        }
                        int indexU = view.askProductIndex(model.getProducts());
                        String newName = view.askProductName();
                        model.updateProduct(indexU, newName);
                        view.showMessage("Producto actualizado.");
                        break;

                    case "eliminar":
                        if (model.getProducts().isEmpty()) {
                            view.showMessage("No hay productos para eliminar.");
                            break;
                        }
                        int indexD = view.askProductIndex(model.getProducts());
                        model.deleteProduct(indexD);
                        view.showMessage("🗑 Producto eliminado.");
                        break;

                    case "listar":
                        view.showProducts(model.getProducts());
                        break;

                    default:
                        view.showMessage("Acción desconocida.");
                }
            }
        }
    }
}
