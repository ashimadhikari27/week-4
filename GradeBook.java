class Student {
    private String name;
    private int rollNumber;
    private double[] marks;

    Student(String name, int rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }
    public double[] getMarks() { return marks; }
    public void setMarks(double[] marks) { this.marks = marks; }

    double calculateAverage() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total / marks.length;
    }

    void displayInfo() {
        System.out.println("Name: " + name + " | Roll: " + rollNumber + " | Average: " + String.format("%.2f", calculateAverage()));
    }
}

class GraduateStudent extends Student {
    private String thesisTopic;

    GraduateStudent(String name, int rollNumber, double[] marks, String thesisTopic) {
        super(name, rollNumber, marks);
        this.thesisTopic = thesisTopic;
    }

    public String getThesisTopic() { return thesisTopic; }
    public void setThesisTopic(String thesisTopic) { this.thesisTopic = thesisTopic; }

    void printThesisTitle() {
        System.out.println("Thesis Topic: " + thesisTopic);
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        printThesisTitle();
    }
}

public class GradeBook {
    public static void main(String[] args) {
        Student s1 = new Student("Ashim", 007, new double[]{85, 90, 78, 92, 88});
        GraduateStudent s2 = new GraduateStudent("Ashima", 207, new double[]{91, 95, 89, 93, 97}, "AI Boom");

        s1.displayInfo();
        System.out.println();
        s2.displayInfo();
    }
}
