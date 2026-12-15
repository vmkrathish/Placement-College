import java.util.*;

class Employee{
    int emp_id;
    String emp_name;
    double emp_basic_salary;

    Employee(int emp_id, String emp_name, double emp_basic_salary){
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.emp_basic_salary = emp_basic_salary;
    }

    Employee(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Id: ");
        emp_id = sc.nextInt();
        System.out.print("Enter Name: ");
        sc.nextLine();
        emp_name = sc.nextLine();
        System.out.print("Enter basic basic salary: ");
        emp_basic_salary = sc.nextDouble();
    }
}


class Manager extends Employee{
    int team_size;
    
    void display(double bonous){
        System.out.println("Manager's total salary" + (emp_basic_salary + (emp_basic_salary*bonous)));
    }
    
}


public class  EmployeePayroll{
    public static void main(String[] args) {
        Employee E = new Employee();

        E.emp_basic_salary = 20000;
        E.emp_id = 1000;
        E.emp_name = "Rathish";

        Manager E1 = new Manager();

        E1.display(0.2);
        

    }
    
}