package models;


import java.util.ArrayList;
import java.util.List;

public class Company {
    private final String name;
    private final String description;
    private final List<Employee> employees = new ArrayList<>();

    public Company(String name, String description) {
        this.name = name;
        this.description = description;
        

    }
    public void addEmployee(Employee employee){
        employees.add(employee);
        employee.setCompany(this);
    }
    public List<Employee> getEmployees() {
        return employees;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}