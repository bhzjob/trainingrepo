package weekone;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Employe{
    private int id;
    private String employeeName;
    private Double employeeSalary;

    public Employe(int id, String employeeName, Double employeeSalary) {
        this.id = id;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(Double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }
}
public class ExcerciseQ {

    static void main() {

        List<Employe> employeeList = new ArrayList<>();

        addEmployee(employeeList,"Arjun", 35045.78);
        addEmployee(employeeList,"Bhaskar", 12345.78);

        listAllEmployees(employeeList);

        addEmployee(employeeList,"Chandan", 25045.78);

        listAllEmployees(employeeList);

        try(Scanner s = new Scanner(System.in)){
            System.out.println("Enter Employee ID to search :");
            int id = s.nextInt();

            if(!searchEmployee(employeeList,id)){
                System.out.println("Employee with id "+id+" not found");
            }
        }

    }

    static void addEmployee(List<Employe> employeeList,String employeeName, Double employeeSalary){
        int id;
        if(employeeList.isEmpty()){
            id=1;
        }
        else{
            id=employeeList.getLast().getId();
            id++;
        }

        Employe e = new Employe(id,employeeName,employeeSalary);
        employeeList.addLast(e);
        System.out.println("\nEmployee "+id+ " with Name :"+employeeName+ " added");
    }

    static void listAllEmployees(List<Employe> employeeList){

        for(Employe e: employeeList){
            System.out.println("\nEmployee "+e.getId()+ " with Name :"+e.getEmployeeName() + " Salary :"+e.getEmployeeSalary());
        }
    }

    static boolean searchEmployee(List<Employe> employeeList, int id){
        for (Employe e: employeeList){
            if(e.getId()== id){
                System.out.println("Search Result : "+ "\nEmployee "+e.getId()+ " with Name :"+e.getEmployeeName() + " Salary :"+e.getEmployeeSalary());
                return true;
            }
        }

        return false;
    }

}
