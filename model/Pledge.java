package model;

import java.time.LocalDateTime;

public class Pledge {
    private int pledgeId;
    private int userId;
    private String projectId;
    private LocalDateTime pledgeTime;
    private double amount;
    private Integer rewardId;
    private String status;

    public int getPledgeId() { return pledgeId; }
    public void setPledgeId(int pledgeId) { this.pledgeId = pledgeId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }
    public LocalDateTime getPledgeTime() { return pledgeTime; }
    public void setPledgeTime(LocalDateTime pledgeTime) { this.pledgeTime = pledgeTime; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Integer getRewardId() { return rewardId; }
    public void setRewardId(Integer rewardId) { this.rewardId = rewardId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}