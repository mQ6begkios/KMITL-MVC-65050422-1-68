package controller;

import model.DatabaseManager;
import view.LoginView;
import view.ProjectsView;
import javax.swing.JOptionPane;

public class LoginController {
    private LoginView view;
    private DatabaseManager model;
    private static int currentUserId;

    public LoginController(LoginView view, DatabaseManager model) {
        this.view = view;
        this.model = model;
        this.view.addLoginListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = view.getUsername();
        String password = view.getPassword();
        if (model.authenticateUser(username, password)) {
            JOptionPane.showMessageDialog(view, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            view.dispose();
            currentUserId = model.getUserId(username);
            ProjectsView projectsView = new ProjectsView();
            new ProjectsController(projectsView, model);
            projectsView.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(view, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static int getCurrentUserId() {
        return currentUserId;
    }
}