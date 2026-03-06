package za.ac.cput.domain.Repository;

import za.ac.cput.domain.Domain.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    public void save(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> findAll() {
        return employees;
    }

    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getEmployeeNumber() == id) {
                return e;
            }
        }
        return null;
    }

    public void delete(Employee employee) {
        employees.remove(employee);
    }
}
