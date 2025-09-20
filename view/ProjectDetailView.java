package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import model.Project;
import model.RewardTier;
import java.util.List;

public class ProjectDetailView extends JFrame {
    private JLabel projectNameLabel, targetLabel, deadlineLabel, progressLabel, statusLabel;
    private JProgressBar progressBar;
    private JTable rewardsTable;
    private DefaultTableModel rewardsTableModel;
    private JTextField pledgeAmountField;
    private JButton pledgeButton;

    public ProjectDetailView() {
        setTitle("Project Details");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JPanel detailsPanel = new JPanel(new GridLayout(5, 1));
        projectNameLabel = new JLabel("Project Name: ");
        targetLabel = new JLabel("Target: ");
        deadlineLabel = new JLabel("Deadline: ");
        progressLabel = new JLabel("Progress: ");
        statusLabel = new JLabel("Status: ");
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        detailsPanel.add(projectNameLabel);
        detailsPanel.add(targetLabel);
        detailsPanel.add(deadlineLabel);
        detailsPanel.add(progressLabel);
        detailsPanel.add(statusLabel);
        add(detailsPanel, BorderLayout.NORTH);
        rewardsTableModel = new DefaultTableModel(new Object[]{"Reward Name", "Min Pledge", "Quota"}, 0);
        rewardsTable = new JTable(rewardsTableModel);
        JScrollPane scrollPane = new JScrollPane(rewardsTable);
        add(scrollPane, BorderLayout.CENTER);
        JPanel pledgePanel = new JPanel();
        pledgePanel.setLayout(new FlowLayout());
        pledgePanel.add(new JLabel("Pledge Amount: "));
        pledgeAmountField = new JTextField(10);
        pledgePanel.add(pledgeAmountField);
        pledgeButton = new JButton("Pledge Now");
        pledgePanel.add(pledgeButton);
        add(pledgePanel, BorderLayout.SOUTH);
    }
    public void setProjectDetails(Project project) {
        projectNameLabel.setText("Project Name: " + project.getProjectName());
        targetLabel.setText("Target: " + project.getTargetAmount());
        deadlineLabel.setText("Deadline: " + project.getDeadline());
        double progress = (project.getCurrentAmount() / project.getTargetAmount()) * 100;
        progressBar.setValue((int) progress);
        progressLabel.setText(String.format("Progress: %.2f%% (%,.2f / %,.2f)", progress, project.getCurrentAmount(), project.getTargetAmount()));
    }
    public void setRewardsData(List<RewardTier> rewards) {
        rewardsTableModel.setRowCount(0);
        for (RewardTier r : rewards) {
            rewardsTableModel.addRow(new Object[]{r.getRewardName(), r.getMinPledge(), r.getQuota()});
        }
    }
    public String getPledgeAmount() { return pledgeAmountField.getText(); }
    public int getSelectedRewardId() { return -1; }
    public void addPledgeListener(ActionListener listener) { pledgeButton.addActionListener(listener); }
}