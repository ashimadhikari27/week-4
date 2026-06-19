class Person {
    private String name;
    private int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    void getRoleDetails() {
        System.out.println("Name: " + name + " | ID: " + id);
    }
}

class Student extends Person {
    private String program;

    Student(String name, int id, String program) {
        super(name, id);
        this.program = program;
    }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    @Override
    void getRoleDetails() {
        super.getRoleDetails();
        System.out.println("Role: Student | Program: " + program);
    }
}

class Teacher extends Person {
    private String subject;

    Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    void getRoleDetails() {
        super.getRoleDetails();
        System.out.println("Role: Teacher | Subject: " + subject);
    }
}

class Admin extends Person {
    private String department;

    Admin(String name, int id, String department) {
        super(name, id);
        this.department = department;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    void getRoleDetails() {
        super.getRoleDetails();
        System.out.println("Role: Admin | Department: " + department);
    }
}

public class UniversitySystem {
    public static void main(String[] args) {
        Person[] people = {
            new Student("Ram", 01, "Computer Science"),
            new Teacher("srita", 02, "Mathematics"),
            new Admin("hari", 03, "Admissions")
        };

        for (Person p : people) {
            p.getRoleDetails();
            System.out.println();
        }
    }
}
