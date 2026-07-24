package model.dao;

import model.entities.Employee;

import java.util.List;

public interface EmployeeDao {

    Employee save(Employee employee);

    List<Employee> getAll();

}
