package weekone;

//Class is a collection of Object
/*
* Pillars of OOP
* Polymorphism - based on the type of object, the method behavior changes - Dynamic Method Dispatching
* Encapsulation - hide data , privatize it and expose setters and getters to access it
* Inheritance - parent-child relation established using extends keyword , child has features of parent
* Abstraction - hiding the implementation and exposing the method call
* */

public class OOPSconcepts {

    public static void main(String[] args) {
        Employee e1 = new Employee("E100","Akash",34020.88);
        e1.printDetails();
        e1.printInChild();

        Employee e2 = new Manager("E102","Nakul",128822.92,"FS");

        e2.printDetails();
        e2.printInChild();
    }

}
 class Employee{
    //these are instance variable , bound to object instance
    private String employeeId;
    private String employeeName;
    private double employeeSalary;

    public Employee(){
        System.out.println("Employee Object created");
    }

    //Constructor used to initialize state to the instance objects while creating it
    public Employee(String eId,String eName, double eSalary){
        this.employeeId=eId;
        this.employeeName=eName;
        this.employeeSalary=eSalary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public void printDetails(){
        System.out.println("Employee Details :"+ employeeId +"|"+ employeeName + "|"+ employeeSalary +"|");
    }

    public void printInChild(){
        System.out.println("In Parent class");
    }
}

class Manager extends Employee{

    private String department;
    public Manager(String eId, String eName, double eSalary, String dept) {
        super(eId, eName, eSalary);  // parent handles its 3 fields
        this.department = dept;      // Manager handles its own
    }

    @Override
    public void printDetails() {
        System.out.println("Employee Details :"+ super.getEmployeeId() +"|"+ super.getEmployeeName() + "|"+
                super.getEmployeeSalary() +"|"+ department);
    }

    @Override
    public void printInChild() {
        System.out.println("Inherited this from parent");
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
