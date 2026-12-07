
class Course {
    int courseId;
    String courseName;
    double courseFee;

    // Parent class constructor
    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    void displayDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: Rs." + courseFee);
    }

    double calculateFinalFee() {
        return courseFee;
    }
}

class OnlineCourse extends Course {
    String platformName;
    int duration;

    OnlineCourse(int courseId, String courseName, double courseFee,
                 String platformName, int duration) {
        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Online Course Details ---");
        super.displayDetails();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

class OfflineCourse extends Course {
    String classroomLocation;
    String batchTiming;

    OfflineCourse(int courseId, String courseName, double courseFee,
                  String classroomLocation, String batchTiming) {
        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 1500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Offline Course Details ---");
        super.displayDetails();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

public class CourseManagement {
    public static void main(String[] args) {
        OnlineCourse online = new OnlineCourse(
            101, "Java Programming", 5000, "Udemy", 3
        );

        OfflineCourse offline = new OfflineCourse(
            102, "Python Programming", 6000, "Room 205", "10 AM - 12 PM"
        );

        online.displayDetails();
        offline.displayDetails();
    }
}
