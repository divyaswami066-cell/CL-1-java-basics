
class Patient1 {
    // Private data members
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    // Parameterized constructor
    Patient1(int patientId, String name, int age,
             String disease, double consultationFee) {
        this.patientId = patientId;
        this.name = name;
        this.disease = disease;

        setAge(age);
        setConsultationFee(consultationFee);
    }

    // Getters and setters
    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        if (patientId > 0) {
            this.patientId = patientId;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid patient age");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee >= 0) {
            this.consultationFee = consultationFee;
        } else {
            System.out.println("Invalid consultation fee");
        }
    }

    // Display patient information
    void displayPatientInfo() {
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + getDisease());
        System.out.println("Consultation Fee: Rs. " + getConsultationFee());
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Patient1 p1 = new Patient1(101, "Divya", 20, "Fever", 500);
        Patient1 p2 = new Patient1(102, "Priya", 25, "Cold", 300);

        p1.displayPatientInfo();
        p2.displayPatientInfo();

        // Test validation
        p1.setAge(150);
        p2.setConsultationFee(-200);

        // Display records after validation attempts
        p1.displayPatientInfo();
        p2.displayPatientInfo();
    }
}
