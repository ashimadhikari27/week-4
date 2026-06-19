class Employee {
    private String name;
    private int id;
    protected double baseSalary;

    Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    double calculateSalary() {
        return baseSalary;
    }

    void displayInfo() {
        System.out.println("Name: " + name + " | ID: " + id + " | Salary: " + calculateSalary());
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    private int overtimeHours;
    private double overtimeRate;

    Developer(String name, int id, double baseSalary, int overtimeHours, double overtimeRate) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
    }

    public int getOvertimeHours() { return overtimeHours; }
    public void setOvertimeHours(int overtimeHours) { this.overtimeHours = overtimeHours; }
    public double getOvertimeRate() { return overtimeRate; }
    public void setOvertimeRate(double overtimeRate) { this.overtimeRate = overtimeRate; }

    @Override
    double calculateSalary() {
        return baseSalary + overtimeHours * overtimeRate;
    }
}

public class EmployeeSystem {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Don Dai", 01, 80000, 15000),
            new Developer("Ramu", 02, 70000, 20, 500),
            new Manager("sam", 03, 90000, 20000),
            new Developer("vai raja", 04, 60000, 10, 450)
        };

        for (Employee e : employees) {
            e.displayInfo();
        }
    }
}
