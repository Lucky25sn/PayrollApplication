package za.ac.cput.domain.Services;

import za.ac.cput.domain.Domain.Employee;
import za.ac.cput.domain.Domain.Position;
import za.ac.cput.domain.Repository.EmployeeRepository;

public class EmployeeServices {

    private EmployeeRepository repository = new EmployeeRepository();

    public void addEmployee(Employee employee) {
        repository.save(employee);
    }

    public Employee getEmployee(int id) {
        return repository.findById(id);
    }

    public void assignPosition(Employee employee, Position position) {
        employee.setPosition(position);
        position.closePosition();
    }
}