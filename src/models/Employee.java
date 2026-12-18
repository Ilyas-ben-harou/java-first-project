package models;
public class Employee {
    private final String name;
    private final Integer age;
    private final String email;
    private final String position;
    private final Double salary;

    private Company company;

    public Employee(String name, Integer age, String email, String position, Double salary) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.position = position;
        this.salary = salary;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Company getCompany() {
        return company;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }


    public String getEmail() {
        return email;
    }

    public String getPosition() {
        return position;
    }

    public Double getSalary() {
        return salary;
    }
}
