package controller;

import model.DatabaseManager;
import model.Project;
import model.RewardTier;
import view.ProjectDetailView;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.util.List;

public class ProjectDetailController {
    private ProjectDetailView view;
    private DatabaseManager model;
    private String projectId;

    public ProjectDetailController(ProjectDetailView view, DatabaseManager model, String projectId) {
        this.view = view;
        this.model = model;
        this.projectId = projectId;
        loadProjectDetails();
        this.view.addPledgeListener(e -> handlePledge());
    }
    private void loadProjectDetails() {
        Project project = model.getProjectById(projectId);
        if (project != null) {
            List<RewardTier> rewards = model.getRewardsByProjectId(projectId);
            view.setProjectDetails(project);
            view.setRewardsData(rewards);
        } else {
            JOptionPane.showMessageDialog(view, "Project not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void handlePledge() {
        try {
            double amount = Double.parseDouble(view.getPledgeAmount());
            int selectedRewardId = view.getSelectedRewardId();
            Project project = model.getProjectById(projectId);
            if (project.getDeadline().isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(view, "This project has already ended.", "Pledge Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (selectedRewardId != -1) {
                RewardTier reward = model.getRewardById(selectedRewardId);
                if (amount < reward.getMinPledge()) {
                    JOptionPane.showMessageDialog(view, "Pledge amount must be at least " + reward.getMinPledge(), "Pledge Failed", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            if (model.processPledge(LoginController.getCurrentUserId(), projectId, amount, selectedRewardId)) {
                JOptionPane.showMessageDialog(view, "Pledge Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadProjectDetails();
            } else {
                JOptionPane.showMessageDialog(view, "Pledge Failed. Please try again.", "Pledge Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Please enter a valid amount.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}