import java.util.ArrayList;

class Employee {
    private int id;
    private String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}

class Project {
    private String name, duration, status;
    private ArrayList<Employee> team = new ArrayList<>();

    Project(String name, String duration, String status) {
        this.name = name;
        this.duration = duration;
        this.status = status;
    }

    void addEmployee(Employee e) {
        for (Employee x : team) {
            if (x.getId() == e.getId()) {
                System.out.println(e.getName() + " already allocated!");
                return;
            }
        }
        team.add(e);
        System.out.println(e.getName() + " allocated successfully.");
    }

    void report() {
        System.out.println("\nProject: " + name);
        System.out.println("Duration: " + duration);
        System.out.println("Status: " + status);
        System.out.println("Team Members:");
        for (Employee e : team)
            System.out.println(e.getId() + " - " + e.getName());
    }
}

class Team extends Employee {
    Team(int id, String name) {
        super(id, name);
    }
}

class ProjectManager {
    private String name;

    ProjectManager(String name) {
        this.name = name;
    }

    void showReport(Project p) {
        System.out.println("Project Manager: " + name);
        p.report();
    }
}

public class ProjectApp {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Divya");
        Employee e2 = new Employee(2, "Ravi");

        Project p = new Project("Website", "3 Months", "Active");
        ProjectManager pm = new ProjectManager("Kumar");

        p.addEmployee(e1);
        p.addEmployee(e2);
        p.addEmployee(e1);

        pm.showReport(p);
    }
}