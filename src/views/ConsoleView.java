package src.views;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner = new Scanner(System.in);

    public String askRole() {
        System.out.print("Ingrese su rol (admin, vendedor, cliente): ");
        return scanner.nextLine().trim().toLowerCase();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showProducts(List<String> products) {
        System.out.println("=== Lista de Productos ===");
        for (int i = 0; i < products.size(); i++) {
            System.out.println(i + ". " + products.get(i));
        }
    }

    public String askProductName() {
        System.out.print("Ingrese nombre del producto: ");
        return scanner.nextLine();
    }

    public int askProductIndex(List<String> products) {
        showProducts(products);
        System.out.print("Ingrese el índice del producto: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String askAction(List<String> allowedActions) {
        System.out.println("Acciones disponibles: " + allowedActions);
        System.out.print("Seleccione una acción: ");
        return scanner.nextLine().trim().toLowerCase();
    }
}
