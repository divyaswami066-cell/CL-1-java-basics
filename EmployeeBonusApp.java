
class EmployeeBonus {

    // Bonus based on salary and performance rating
    double calculateBonus(double salary, int rating) {
        return salary * rating * 0.05;
    }

    // Bonus based on salary and years of experience
    double calculateBonus(double salary, double experience) {
        return salary * experience * 0.02;
    }

    // Bonus based on salary, performance rating, and experience
    double calculateBonus(double salary, int rating, int experience) {
        return salary * rating * 0.03
                + salary * experience * 0.01;
    }
}

public class EmployeeBonusApp {
    public static void main(String[] args) {

        EmployeeBonus e = new EmployeeBonus();

        System.out.println("Bonus based on performance: Rs."
                + e.calculateBonus(30000.0, 4));

        System.out.println("Bonus based on experience: Rs."
                + e.calculateBonus(30000.0, 5.0));

        System.out.println("Bonus based on performance and experience: Rs."
                + e.calculateBonus(30000.0, 4, 5));
    }
}
