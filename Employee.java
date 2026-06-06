package employeebootcamp;

public class Employee {
    String employeeName;
    static int count = 0;

    Employee(String name) {
        employeeName = name;
        count++;
    }

    void display() {
        System.out.println("Employee Name: " + employeeName);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Arun");
        Employee e2 = new Employee("Priya");
        Employee e3 = new Employee("Rahul");

        e1.display();
        e2.display();
        e3.display();

        System.out.println("Total Number of Employees: " + count);
    }
}