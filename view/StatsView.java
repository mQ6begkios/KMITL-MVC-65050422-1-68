package view;

import javax.swing.*;
import java.awt.*;

public class StatsView extends JFrame {
    private JLabel successfulPledgesLabel, rejectedPledgesLabel;

    public StatsView() {
        setTitle("Statistics");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 1, 10, 10));

        successfulPledgesLabel = new JLabel("Successful Pledges: ");
        rejectedPledgesLabel = new JLabel("Rejected Pledges: ");

        add(successfulPledgesLabel);
        add(rejectedPledgesLabel);
    }
    
    public void setSuccessfulPledges(int count) {
        successfulPledgesLabel.setText("Successful Pledges: " + count);
    }
    
    public void setRejectedPledges(int count) {
        rejectedPledgesLabel.setText("Rejected Pledges: " + count);
    }
}