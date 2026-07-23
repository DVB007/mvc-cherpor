package dto;

import model.entities.Employee;

public class EmployeeMapper {

    public Employee fromEmployeeCreateRequest(EmployeeCreateRequest request){

        return new Employee(
                request.name(),
                request.salary(),
                request.hireDate()
        );
    }
}
