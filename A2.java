public class Employee {
    String employeeName;
    static int count = 0;

    public Employee(String name) {
        employeeName = name;
        count++;   // increment when object is created
    }

    public void display() {
        System.out.println("Employee Name : " + employeeName);
    }

    public static void showCount() {
        System.out.println("Total Employees : " + count);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Raj");
        Employee e2 = new Employee("Kumar");
        Employee e3 = new Employee("Arun");

        e1.display();
        e2.display();
        e3.display();

        Employee.showCount();
    }
}