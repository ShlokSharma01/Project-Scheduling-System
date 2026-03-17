import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private List<Project> inMemoryDatabase;
    private int idCounter;

    public DatabaseManager() {
        this.inMemoryDatabase = new ArrayList<>();
        this.idCounter = 1;

        // Load initial mock data
        addProject("Website Revamp", 3, 5000.00);
        addProject("Mobile App Fixes", 1, 2000.00);
        addProject("Cloud Migration", 4, 15000.00);
        addProject("Security Audit", 2, 8000.00);
        addProject("E-commerce Setup", 5, 12000.00);
        addProject("Data Analytics", 3, 7500.00);
        addProject("AI Integration", 5, 20000.00);
    }

    public void addProject(String title, int deadline, double expectedRevenue) {
        Project newProject = new Project(idCounter++, title, deadline, expectedRevenue);
        inMemoryDatabase.add(newProject);
        System.out.println("Project successfully added.");
    }

    public List<Project> getAllProjects() {
        // Return a copy to mimic reading from a separate database store
        return new ArrayList<>(inMemoryDatabase);
    }
}
