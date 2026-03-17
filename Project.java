public class Project {
    private int id;
    private String title;
    private int deadline;
    private double expectedRevenue;
    private double mlScore;

    public Project(int id, String title, int deadline, double expectedRevenue) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.expectedRevenue = expectedRevenue;
        this.mlScore = 0.0;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDeadline() {
        return deadline;
    }

    public double getExpectedRevenue() {
        return expectedRevenue;
    }

    public double getMlScore() {
        return mlScore;
    }

    public void setMlScore(double mlScore) {
        this.mlScore = mlScore;
    }

    @Override
    public String toString() {
        return String.format("Project[ID=%d, Title='%s', Deadline=%d, Revenue=%.2f, MLScore=%.2f]", 
                id, title, deadline, expectedRevenue, mlScore);
    }
}
