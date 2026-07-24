package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    //save = create
    EmployeeResponse createEmployee(EmployeeCreateDto createDto);

    //int offset,int limit => pagination in service
    List<EmployeeResponse> getAllEmployee();

}
