import models.Company;
import models.Employee;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        String nx = "yes";
        Boolean answer = true;
        String nameemp;
        Integer age;
        String email;
        String position;
        Double salary;

        String namecomp;
        String description; 
        while (answer) {
            System.out.println("Enter company name:");
            namecomp = sc.nextLine();
            System.out.println("Enter company description:");
            description = sc.nextLine();

            System.out.println("Enter employee name:");
            nameemp = sc.nextLine();
            System.out.println("Enter employee age:");
            age = sc.nextInt();
            sc.nextLine(); // Consume the newline character left by nextInt()
            System.out.println("Enter employee email:");
            email = sc.nextLine();
            System.out.println("Enter employee position:");
            position = sc.nextLine();
            System.out.println("Enter employee salary:");
            salary = sc.nextDouble();
            sc.nextLine();

            Company comp = new Company(namecomp, description);
            Employee employee = new Employee(nameemp, age, email, position, salary);
            comp.addEmployee(employee);
            System.out.println("Company " + comp.getName() + "created successfully!");
            System.out.println(
                    "Employee " + employee.getName() + " added to company " + comp.getName() + " successfully!");
            System.out.println("do you want to create another company and employee? (yes/no)");
            nx = sc.nextLine();
            answer = "yes".equals(nx);
        }
        sc.close();

        var company1 = new Company("Twily", "A leading technology company");
        var company2 = new Company("TechCorp", "Innovative solutions for modern problems");

        var employee1 = new Employee("Alice", 30, "alice@twily.com", "Software Engineer", 75000.0);
        var employee2 = new Employee("Bob", 25, "bob@techcorp.com", "Data Analyst", 60000.0);
        var employee3 = new Employee("Charlie", 28, "charlie@twily.com", "Product Manager", 80000.0);
        var employee4 = new Employee("Diana", 32, "diana@techcorp.com", "HR Specialist", 55000.0);
        var employee5 = new Employee("Ethan", 29, "ethan@twily.com", "Marketing Coordinator", 50000.0);

        company1.addEmployee(employee1);
        company2.addEmployee(employee2);
        company1.addEmployee(employee3);
        company2.addEmployee(employee4);
        company1.addEmployee(employee5);

        displayCompanyEmployees(company1);
        displayCompanyEmployees(company2);
    }

    public static void displayCompanyEmployees(Company company) {
        System.out.println("Employees of " + company.getName() + ":");
        for (Employee employee : company.getEmployees()) {
            System.out.println(
                    "Name: " + employee.getName() + ", Age: " + employee.getAge() + ", Email: " + employee.getEmail()
                            + ", Position: " + employee.getPosition() + ", Salary: " + employee.getSalary());
        }
        System.out.println();
    }
}
