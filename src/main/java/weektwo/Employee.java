package weektwo;

public class Employee {
    private String id, name, department;
    private double salary;
    private boolean active;
    private int yearsExp;

    public Employee(String id, String name, String department, double salary, boolean active, int yearsExp) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.active = active;
        this.yearsExp = yearsExp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getYearsExp() {
        return yearsExp;
    }

    public void setYearsExp(int yearsExp) {
        this.yearsExp = yearsExp;
    }

    @Override
    public String toString() {
        return "Employee{id='" + id + "', name='" + name +
                "', dept='" + department + "', salary=" + salary +
                ", active=" + active + ", yearsExp=" + yearsExp + "}";
    }
}
