package model;

public class RewardTier {
    private int rewardId;
    private String rewardName;
    private double minPledge;
    private int quota;
    private String projectId;

    public int getRewardId() { return rewardId; }
    public void setRewardId(int rewardId) { this.rewardId = rewardId; }
    public String getRewardName() { return rewardName; }
    public void setRewardName(String rewardName) { this.rewardName = rewardName; }
    public double getMinPledge() { return minPledge; }
    public void setMinPledge(double minPledge) { this.minPledge = minPledge; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }
}