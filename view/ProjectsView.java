package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import model.Project;

public class ProjectsView extends JFrame {
    private JTable projectsTable;
    private DefaultTableModel tableModel;
    private JButton detailsButton;
    private JButton statsButton;

    public ProjectsView() {
        setTitle("Crowdfunding Projects");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Target", "Current", "Deadline", "Category"}, 0);
        projectsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(projectsTable);
        
        detailsButton = new JButton("View Details");
        statsButton = new JButton("View Stats");

        JPanel controlPanel = new JPanel();
        controlPanel.add(detailsButton);
        controlPanel.add(statsButton);
        
        add(scrollPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }
    
    public void setProjectsData(List<Project> projects) {
        tableModel.setRowCount(0);
        for (Project p : projects) {
            tableModel.addRow(new Object[]{p.getProjectId(), p.getProjectName(), p.getTargetAmount(), p.getCurrentAmount(), p.getDeadline(), p.getCategory()});
        }
    }
    
    public String getSelectedProjectId() {
        int selectedRow = projectsTable.getSelectedRow();
        return selectedRow != -1 ? (String) tableModel.getValueAt(selectedRow, 0) : null;
    }
    
    public void addDetailsListener(ActionListener listener) { 
        detailsButton.addActionListener(listener); 
    }
    
    public void addStatsListener(ActionListener listener) { 
        statsButton.addActionListener(listener); 
    }
}