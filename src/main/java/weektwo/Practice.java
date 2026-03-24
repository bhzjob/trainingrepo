package weektwo;


import java.util.function.*;
import java.util.List;

public class Practice {

    private List<Employee> employees = List.of(
            new Employee("E001", "Ravi",   "Engineering", 85000, true,  6),
            new Employee("E002", "Sneha",  "HR",           52000, true,  2),
            new Employee("E003", "Arjun",  "Engineering",  95000, false, 8),
            new Employee("E004", "Meena",  "Finance",       61000, true,  4),
            new Employee("E005", "Karthik","Engineering",  72000, true,  3)
    );

    // Q1: Return a Predicate that checks if an employee is in a given department
    public Predicate<Employee> byDepartment(String dept) {
        // TODO
        return employee -> employee.getDepartment().equals(dept);
    }

    // Q2: Return a Function that extracts an employee's full display label:
    //     "Ravi (Engineering) - ₹85000"
    public Function<Employee, String> toDisplayLabel() {
        // TODO
        return new Function<Employee, String>() {
            @Override
            public String apply(Employee employee) {
                return employee.getName() + "(" +employee.getDepartment()+") -" +employee.getSalary() ;
            }
        };
    }

    // Q3: Return a Consumer that prints: "AUDIT: <id> accessed by <accessor>"
    public Consumer<Employee> auditLog(String accessor) {
        // TODO
        return new Consumer<Employee>() {
            @Override
            public void accept(Employee employee) {
                System.out.println("AUDIT: "+employee.getId()+ "accessed by "+ employee.getName());
            }
        };
    }

    // Q4: Return a Supplier that builds a default "guest" employee
    public Supplier<Employee> defaultEmployee() {
        // TODO
        return ()-> new Employee("DEF","DEF","DEF",0.0,true,0);
    }

    // Q5: Combine byDepartment("Engineering") AND isActive AND yearsExp > 4
    //     using Predicate composition — no new Predicate, chain existing ones
    public Predicate<Employee> seniorActiveEngineers() {
        // TODO
        Predicate<Employee> isDept = employee -> employee.getDepartment().equals("Engineering");
        Predicate<Employee> isActive = employee -> employee.isActive();
        Predicate<Employee> year4 = employee -> employee.getYearsExp()>4;

        return isDept.and(isActive).and(year4);
    }
}