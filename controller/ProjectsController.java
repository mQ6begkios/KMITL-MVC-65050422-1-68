package controller;



import model.DatabaseManager;
import model.Project;
import view.ProjectsView;
import view.ProjectDetailView;
import view.StatsView;
import java.util.List;
import javax.swing.JOptionPane;



public class ProjectsController {
    private ProjectsView view;
    private DatabaseManager model;



    public ProjectsController(ProjectsView view, DatabaseManager model) {
        this.view = view;
        this.model = model;
        this.view.addDetailsListener(e -> showProjectDetails());
        this.view.addStatsListener(e -> showStatsView());
        loadProjects();
    }
   
    private void loadProjects() {
        List<Project> projects = model.getAllProjects();
        view.setProjectsData(projects);
    }
   
    private void showProjectDetails() {
        String projectId = view.getSelectedProjectId();
        if (projectId != null) {
            ProjectDetailView detailView = new ProjectDetailView();
            new ProjectDetailController(detailView, model, projectId);
            detailView.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(view, "Please select a project.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }



    private void showStatsView() {
        StatsView statsView = new StatsView();
        new StatsController(statsView, model);
        statsView.setVisible(true);
    }
}