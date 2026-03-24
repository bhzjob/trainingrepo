package weektwo;

public class EmployeeDTO {


    // Pre Process Entity as per requirements , to transfer data based on selection
    private String id,name;
    private double salary;
    public EmployeeDTO(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

}
