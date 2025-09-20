package controller;

import model.DatabaseManager;
import view.StatsView;
import java.util.List;

public class StatsController {
    private StatsView view;
    private DatabaseManager model;

    public StatsController(StatsView view, DatabaseManager model) {
        this.view = view;
        this.model = model;
        loadStatistics();
    }

    private void loadStatistics() {
    
        int successfulPledges = 0;
        int rejectedPledges = 0;

        view.setSuccessfulPledges(successfulPledges);
        view.setRejectedPledges(rejectedPledges);
    }
}