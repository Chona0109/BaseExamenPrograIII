package sistema;

import sistema.presentation.Controller;
import sistema.presentation.Model;
import sistema.presentation.View;

public class Application {
    public static void main(String[] args) {
        Model model = new Model();
        View view = new View();
        Controller controller = new Controller(model, view);

        view.setVisible(true);
    }
}