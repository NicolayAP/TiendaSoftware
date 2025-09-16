

import src.models.ProductModel;
import src.presenters.ProductPresenter;
import src.views.ConsoleView;

public class Main {
    
    public static void main(String[] args) {
        ProductModel model = new ProductModel();
        ConsoleView view = new ConsoleView();
        ProductPresenter presenter = new ProductPresenter(model, view);
        presenter.start();
    }
}


