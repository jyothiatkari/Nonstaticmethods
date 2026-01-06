public class Employee {
    int employeeId;
    String name;
    double salary;
    public int calculateAnnualSalary()
{
    double annualSalary=salary*12;
    System.out.println("Annual salary of the employee is"+annualSalary);
    return 0;
}
public void displayEmployeeDetails()
{
    System.out.println("Employee ID: "+employeeId);
    System.out.println("Employee Name: "+name);
    System.out.println("Employee Salary: "+salary);
}
public static void main(String args[]){
    Employee emp1=new Employee();
    System.out.println("Details of Employee 1:");
    emp1.employeeId=101;
    emp1.name="John Doe";
    emp1.salary=5000.50;
    emp1.displayEmployeeDetails();
    emp1.calculateAnnualSalary();
    Employee emp2=new Employee();
    System.out.println("Details of Employee 2:");
    emp2.employeeId=102;
    emp2.name="Jyothi";
    emp2.salary=6000.75;
    emp2.displayEmployeeDetails();
    emp2.calculateAnnualSalary();
    System.out.println("Details of Employee 3:");
    Employee emp3=new Employee();
    emp3.employeeId=103;
    emp3.name="Bob Johnson";
    emp3.salary=5000.50;
    emp3.displayEmployeeDetails();
    emp3.calculateAnnualSalary();
    System.out.println("Details of Employee 4:");
    Employee emp4=new Employee();
    emp4.employeeId=104;
    emp4.name="Alice Brown";
    emp4.salary=7000.25;
    emp4.displayEmployeeDetails();
    emp4.calculateAnnualSalary();
    System.out.println("Details of Employee 5:");
    Employee emp5=new Employee();
    emp5.employeeId=105;
    emp5.name="John Doe";
    emp5.salary=5000.50;
    emp5.displayEmployeeDetails();
    emp5.calculateAnnualSalary();
   
}
}