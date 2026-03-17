import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DatabaseManager db = new DatabaseManager();
        Scheduler scheduler = new Scheduler();

        while (true) {
            System.out.println("\n=============================================");
            System.out.println("   ProManage Solutions Pvt. Ltd. Scheduler   ");
            System.out.println("=============================================");
            System.out.println("1. Add New Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Generate Weekly Schedule");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Project Title: ");
                    String title = scanner.nextLine();

                    int deadline = 0;
                    while (deadline < 1 || deadline > 5) {
                        System.out.print("Enter Deadline (1-5, where 1=Mon, 5=Fri): ");
                        try {
                            deadline = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number between 1 and 5.");
                        }
                    }

                    System.out.print("Enter Expected Revenue: ");
                    double revenue = 0.0;
                    try {
                        revenue = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid revenue. Defaulting to 0.0");
                    }

                    db.addProject(title, deadline, revenue);
                    break;

                case 2:
                    List<Project> allProjects = db.getAllProjects();
                    System.out.println("\n--- All Projects ---");
                    System.out.printf("%-5s | %-20s | %-8s | %-10s\n", "ID", "Title", "Deadline", "Revenue");
                    System.out.println("---------------------------------------------------------");
                    if (allProjects.isEmpty()) {
                        System.out.println("No projects found or database connection failed.");
                    } else {
                        for (Project p : allProjects) {
                            System.out.printf("%-5d | %-20s | %-8d | %-10.2f\n",
                                    p.getId(), p.getTitle(), p.getDeadline(), p.getExpectedRevenue());
                        }
                    }
                    break;

                case 3:
                    List<Project> pendingProjects = db.getAllProjects();
                    if (pendingProjects.isEmpty()) {
                        System.out.println("No projects available to schedule.");
                        break;
                    }

                    Project[] weeklySchedule = scheduler.generateWeeklySchedule(pendingProjects);

                    String[] days = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" };
                    double totalRevenue = 0.0;

                    System.out.println("\n--- Optimal Weekly Schedule ---");
                    for (int i = 0; i < 5; i++) {
                        System.out.print(String.format("%-10s : ", days[i]));
                        if (weeklySchedule[i] != null) {
                            System.out.println(weeklySchedule[i].getTitle()
                                    + " (Revenue: $" + weeklySchedule[i].getExpectedRevenue() + ")");
                            totalRevenue += weeklySchedule[i].getExpectedRevenue();
                        } else {
                            System.out.println("No project assigned");
                        }
                    }
                    System.out.println("-------------------------------");
                    System.out.println("Total Expected Weekly Revenue: $" + totalRevenue);
                    break;

                case 0:
                    System.out.println("Exiting System. Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
