class Employee {
    String name;
    double salary;
    Employee(String n, double s) {
        name = n;
        salary = s;
    }
    double getSalary() {
        return salary;
    }
}

public class EmployeeOOP {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("A", 35000),
            new Employee("B", 48000),
            new Employee("C", 52000),
            new Employee("D", 41000)
        };
        double max = employees[0].getSalary();
        for (Employee e : employees) {
            if (e.getSalary() > max) {
                max = e.getSalary();
            }
        }
        System.out.println(max);
    }
}\`