package weektwo;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

//Functional Interfaces are Single Abstract Method interfaces, lambda is used to implement it
public class FuncInterfacesDemo {

    //Types :
    //Predicate<T> : T-> returns boolean

    private List<Employee> employeeList = new ArrayList<>(List.of(
            new Employee("E001", "Ravi",    "Engineering", 85000, true,  6),
            new Employee("E002", "Sneha",   "HR",           52000, true,  2),
            new Employee("E003", "Arjun",   "Engineering",  95000, false, 8),
            new Employee("E004", "Meena",   "Finance",       61000, true,  4),
            new Employee("E005", "Karthik", "Engineering",  72000, true,  3)
    ));

    public List<Employee> filterEmployees(Predicate<Employee> condition){
        return employeeList.stream()
                .filter(condition)
                .collect(Collectors.toList());
    }


    //Function<T,R> : takes in one input and transforms to other R return type

    public <R> List<R> mapEmployees(Function<Employee,R> mapper){
        return employeeList.stream()
                .map(mapper)
                .collect(Collectors.toList());
    }

    //Consumer<T> , takes in input and does not return anything
    public void processAll(Consumer<Employee> action){
        employeeList.forEach(action);
    }

    // Use case: lazy creation, default values, factory methods
    public Employee getOrDefault(String id, Supplier<Employee> defaultSupplier) {
        return employeeList.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseGet(defaultSupplier);   // <-- Supplier used here
    }
}
