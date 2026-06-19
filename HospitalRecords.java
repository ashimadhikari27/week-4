class Patient {
    private String name;
    private int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    void getTreatmentPlan() {
        System.out.println("Patient: " + name + " | Age: " + age);
        System.out.println("Treatment Plan: General consultation and medication.");
    }
}

class InPatient extends Patient {
    private int roomNumber;

    InPatient(String name, int age, int roomNumber) {
        super(name, age);
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    @Override
    void getTreatmentPlan() {
        System.out.println("Patient: " + getName() + " | Age: " + getAge() + " | Room: " + roomNumber);
        System.out.println("Treatment Plan: Full hospitalization , daily doctor rounds, and physiotherapy.");
    }
}

class OutPatient extends Patient {
    private String appointmentDate;

    OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }

    @Override
    void getTreatmentPlan() {
        System.out.println("Patient: " + getName() + " | Age: " + getAge() + " | Appointment: " + appointmentDate);
        System.out.println("Treatment Plan: Outpatient follow-up  prescribed medication and next appointment scheduled.");
    }
}

public class HospitalRecords {
    public static void main(String[] args) {
        Patient[] patients = {
            new InPatient("Sita Rai", 45, 302),
            new OutPatient("Ram Kumar sing", 30, "2025-07-10")
        };

        for (Patient p : patients) {
            p.getTreatmentPlan();
            System.out.println();
        }
    }
}
