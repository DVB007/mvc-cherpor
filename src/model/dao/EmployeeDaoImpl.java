package model.dao;

import database.EmployeeDb;
import model.entities.Employee;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{

    private final EmployeeDb employeeDb;

    public EmployeeDaoImpl(EmployeeDb employeeDb){
        this.employeeDb = employeeDb;
    }

    @Override
    //save to ArrayList
    public Employee save(Employee employee) {
        employeeDb.getEmployeeList().add(employee);
        return employee;
    }

    @Override
    public List<Employee> getAll() {
        //return ArrayList
        return employeeDb.getEmployeeList();
    }
}
