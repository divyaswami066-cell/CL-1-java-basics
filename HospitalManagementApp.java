class Person {
    String name;
    int id;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Doctor extends Person {
    String specialization;
    double fee;

    Doctor(int id, String name, String specialization, double fee) {
        super(id, name);
        this.specialization = specialization;
        this.fee = fee;
    }
}

class Patient extends Person {
    int age;

    Patient(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date, time;
    boolean booked = false;

    Appointment(Doctor d, Patient p, String date, String time) {
        doctor = d;
        patient = p;
        this.date = date;
        this.time = time;
    }

    void book() {
        if (booked) {
            System.out.println("Slot already booked!");
        } else {
            booked = true;
            System.out.println("Appointment booked successfully!");
        }
    }

    void display() {
        if (booked) {
            System.out.println("Doctor: " + doctor.name);
            System.out.println("Specialization: " + doctor.specialization);
            System.out.println("Patient: " + patient.name);
            System.out.println("Age: " + patient.age);
            System.out.println("Date: " + date);
            System.out.println("Time: " + time);
            System.out.println("Fee: Rs." + doctor.fee);
        }
    }
}

public class HospitalManagementApp {
    public static void main(String[] args) {
        Doctor d = new Doctor(101, "Kumar", "Cardiology", 500);
        Patient p1 = new Patient(201, "Divya", 20);
        Patient p2 = new Patient(202, "Ravi", 25);

        Appointment a = new Appointment(d, p1, "10-12-2026", "10:00 AM");

        a.book();
        a.display();

        System.out.println("Second booking attempt by " + p2.name);
        a.book();
    }
}