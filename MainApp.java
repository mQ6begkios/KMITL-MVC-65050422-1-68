import controller.LoginController;
import model.DatabaseManager;
import view.LoginView;
import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DatabaseManager model = new DatabaseManager();
            LoginView loginView = new LoginView();
            new LoginController(loginView, model);
            loginView.setVisible(true);
        });
    }
}