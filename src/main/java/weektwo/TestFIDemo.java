package weektwo;

import java.util.List;

public class TestFIDemo {
    static void main() {
        FuncInterfacesDemo obj = new FuncInterfacesDemo();

        List<Employee> filteredList = obj.filterEmployees(
                e -> e.isActive() && e.getDepartment().equals("Engineering"));

        System.out.println("Filtered list "+ filteredList);

       List<EmployeeDTO> dtos =  obj.mapEmployees(employee -> new EmployeeDTO(employee.getId(),employee.getName(),employee.getSalary()));

        System.out.println("--------------\nDTOs: ");

        for (EmployeeDTO e : dtos){
            System.out.println("\n"+e.getId() + " Name "+e.getName() + " Salary "+e.getSalary());
        }

        obj.processAll(employee -> System.out.println("Checked record "+ employee.getId() ));

        obj.getOrDefault("E002",()-> {
            return new Employee("EDEF", "NA", "NA",0.00,true,0);
        });

    }
}
