package model;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DatabaseManager {

    public DatabaseManager() {
        // No database setup is needed here
    }

    // Helper method to write a list of objects to a CSV file
    private <T> void writeToCsv(String filePath, List<T> data, String header) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(header);
            bw.newLine();
            for (T item : data) {
                if (item instanceof Pledge) {
                    Pledge p = (Pledge) item;
                    bw.write(p.getPledgeId() + "," + p.getUserId() + "," + p.getProjectId() + "," + p.getPledgeTime() + "," + p.getAmount() + "," + (p.getRewardId() != null ? p.getRewardId() : "") + "," + p.getStatus());
                }
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        String filePath = "data/projects.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 6) {
                    Project project = new Project();
                    project.setProjectId(values[0].trim());
                    project.setProjectName(values[1].trim());
                    project.setTargetAmount(Double.parseDouble(values[2].trim()));
                    project.setDeadline(LocalDate.parse(values[3].trim()));
                    project.setCurrentAmount(Double.parseDouble(values[4].trim()));
                    project.setCategory(values[5].trim());
                    projects.add(project);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return projects;
    }

    public boolean authenticateUser(String username, String password) {
        String filePath = "data/users.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3 && values[1].trim().equals(username) && values[2].trim().equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getUserId(String username) {
        String filePath = "data/users.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 2 && values[1].trim().equals(username)) {
                    return Integer.parseInt(values[0].trim());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public Project getProjectById(String projectId) {
        String filePath = "data/projects.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 6 && values[0].trim().equals(projectId)) {
                    Project project = new Project();
                    project.setProjectId(values[0].trim());
                    project.setProjectName(values[1].trim());
                    project.setTargetAmount(Double.parseDouble(values[2].trim()));
                    project.setDeadline(LocalDate.parse(values[3].trim()));
                    project.setCurrentAmount(Double.parseDouble(values[4].trim()));
                    project.setCategory(values[5].trim());
                    return project;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<RewardTier> getRewardsByProjectId(String projectId) {
        List<RewardTier> rewards = new ArrayList<>();
        String filePath = "data/rewards.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 5 && values[4].trim().equals(projectId)) {
                    RewardTier reward = new RewardTier();
                    reward.setRewardId(Integer.parseInt(values[0].trim()));
                    reward.setRewardName(values[1].trim());
                    reward.setMinPledge(Double.parseDouble(values[2].trim()));
                    reward.setQuota(Integer.parseInt(values[3].trim()));
                    reward.setProjectId(values[4].trim());
                    rewards.add(reward);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rewards;
    }

    public RewardTier getRewardById(int rewardId) {
        String filePath = "data/rewards.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 4 && Integer.parseInt(values[0].trim()) == rewardId) {
                    RewardTier reward = new RewardTier();
                    reward.setRewardId(Integer.parseInt(values[0].trim()));
                    reward.setRewardName(values[1].trim());
                    reward.setMinPledge(Double.parseDouble(values[2].trim()));
                    reward.setQuota(Integer.parseInt(values[3].trim()));
                    reward.setProjectId(values[4].trim());
                    return reward;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean processPledge(int userId, String projectId, double amount, Integer rewardId) {
        // Read all projects
        List<Project> projects = getAllProjects();
        // Update the project's current amount
        projects.stream().filter(p -> p.getProjectId().equals(projectId)).findFirst().ifPresent(p -> p.setCurrentAmount(p.getCurrentAmount() + amount));
        // Write the updated projects back to the CSV
        writeToCsv("data/projects.csv", projects, "project_id,project_name,target_amount,deadline,current_amount,category");

        // Read all pledges
        List<Pledge> pledges = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("data/pledges.csv"))) {
            String line = br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                // Parse and add existing pledges
                Pledge p = new Pledge();
                p.setPledgeId(Integer.parseInt(values[0].trim()));
                p.setUserId(Integer.parseInt(values[1].trim()));
                p.setProjectId(values[2].trim());
                p.setPledgeTime(java.time.LocalDateTime.parse(values[3].trim()));
                p.setAmount(Double.parseDouble(values[4].trim()));
                p.setRewardId(values[5].trim().isEmpty() ? null : Integer.parseInt(values[5].trim()));
                p.setStatus(values[6].trim());
                pledges.add(p);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Create a new pledge
        Pledge newPledge = new Pledge();
        newPledge.setPledgeId(pledges.size() > 0 ? pledges.get(pledges.size() - 1).getPledgeId() + 1 : 1);
        newPledge.setUserId(userId);
        newPledge.setProjectId(projectId);
        newPledge.setPledgeTime(java.time.LocalDateTime.now());
        newPledge.setAmount(amount);
        newPledge.setRewardId(rewardId);
        newPledge.setStatus("Success");
        pledges.add(newPledge);
        // Write all pledges back to the CSV
        writeToCsv("data/pledges.csv", pledges, "pledge_id,user_id,project_id,pledge_time,amount,reward_id,status");
        return true;
    }

    public int countSuccessfulPledges() {
        int count = 0;
        String filePath = "data/pledges.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 7 && values[6].trim().equals("Success")) {
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return count;
    }

    public int countRejectedPledges() {
        int count = 0;
        String filePath = "data/pledges.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 7 && values[6].trim().equals("Rejected")) {
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return count;
    }
}