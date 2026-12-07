
abstract class Attendance {
    String employeeName;
    String date;

    Attendance(String employeeName, String date) {
        this.employeeName = employeeName;
        this.date = date;
    }

    // Abstract method
    abstract double calculateWorkingHours();

    // Concrete method
    void displayAttendance() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Date: " + date);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    double loginTime;
    double logoutTime;
    double breakHours;

    OfficeAttendance(String employeeName, String date,
                     double loginTime, double logoutTime,
                     double breakHours) {
        super(employeeName, date);
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return logoutTime - loginTime - breakHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Office Attendance Report ---");
        super.displayAttendance();
    }
}

class RemoteAttendance extends Attendance {
    double taskHours;
    double meetingHours;

    RemoteAttendance(String employeeName, String date,
                     double taskHours, double meetingHours) {
        super(employeeName, date);
        this.taskHours = taskHours;
        this.meetingHours = meetingHours;
    }

    @Override
    double calculateWorkingHours() {
        return taskHours + meetingHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Remote Attendance Report ---");
        super.displayAttendance();
    }
}

public class AttendanceApp {
    public static void main(String[] args) {

        Attendance a1 = new OfficeAttendance(
            "Ravi", "07-12-2026", 9.0, 17.0, 1.0
        );

        Attendance a2 = new RemoteAttendance(
            "Sita", "07-12-2026", 5.0, 2.0
        );

        a1.displayAttendance();
        a2.displayAttendance();
    }
}
