import java.util.List;

public class Scheduler {
    private MLScoringModel mlModel;

    public Scheduler() {
        this.mlModel = new MLScoringModel();
    }

    /**
     * Implements a Greedy Job Scheduling algorithm.
     * 1. Computes the ML profitability score for each project.
     * 2. Sorts projects in descending order based on the ML score.
     * 3. Assigns the project to the latest available day before or on its deadline.
     */
    public Project[] generateWeeklySchedule(List<Project> projects) {
        // Step 1: Compute ML score for each project
        for (Project p : projects) {
            p.setMlScore(mlModel.predictProfitabilityScore(p));
        }

        // Step 2: Sort projects by score descending
        projects.sort((p1, p2) -> Double.compare(p2.getMlScore(), p1.getMlScore()));

        // Step 3 & 4: Assignment array for 5 days (index 0=Mon, 4=Fri)
        Project[] schedule = new Project[5];
        
        for (Project p : projects) {
            // Find latest available day before or on the deadline.
            // Deadline 1 = Monday (index 0). Deadline 5 = Friday (index 4).
            int maxSlot = Math.min(p.getDeadline() - 1, 4);
            
            // Step 5: Assign exactly one project per day
            for (int i = maxSlot; i >= 0; i--) {
                if (schedule[i] == null) {
                    schedule[i] = p;
                    break;
                }
            }
        }
        
        return schedule;
    }
}
