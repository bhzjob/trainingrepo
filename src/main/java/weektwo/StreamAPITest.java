package weektwo;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamAPITest {
    static void main() {

        System.out.println(activeEmployeeNamesSorted());
        System.out.println(totalEngineeringSalary());

        System.out.println(findById("E001"));

        System.out.println(activeEmployeeNamesSorted());
        System.out.println("Grouped by dept");

        for (Map.Entry<String,List<Employee>> mp : groupByDepartment().entrySet()){
            System.out.println(mp.getKey() + " "+mp.getValue());
        }
    }

    public static List<Employee> employees = List.of(
            new Employee("E001", "Ravi",    "Engineering", 85000, true,  6),
            new Employee("E002", "Sneha",   "HR",           52000, true,  2),
            new Employee("E003", "Arjun",   "Engineering",  95000, false, 8),
            new Employee("E004", "Meena",   "Finance",       61000, true,  4),
            new Employee("E005", "Karthik", "Engineering",  72000, true,  3)
    );

    // Q1: Get names of all active employees, sorted A-Z
    public static List<String> activeEmployeeNamesSorted() {
        return employees.stream()
                .filter(emp -> emp.isActive())
                .sorted(Comparator.comparing(Employee::getName))
                .map(emp -> emp.getName())
                .collect(Collectors.toList());
    }

    // Q2: Get total salary of Engineering department employees
    public static double totalEngineeringSalary() {
        return employees.stream()
                .filter(emp -> emp.getDepartment().equals("Engineering"))
                .mapToDouble(emp -> emp.getSalary())
                .sum();
    }

    // Q3: Find employee by ID — return Optional
    public static Optional<Employee> findById(String id) {
        return employees.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst();
    }

    // Q4: Get a Map of department name → list of employees in that dept
    public static Map<String, List<Employee>> groupByDepartment() {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

//    // Q5: Get display labels (from Q2 last time) for active employees
//    //     sorted by salary descending
    public static List<String> activeEmployeeLabels() {
        return employees.stream()
                .filter(e -> e.isActive())
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .map(e -> e.getName())
                .collect(Collectors.toList());

    }
}

