package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.dao.EmployeeDao;
import model.entities.Employee;

import java.time.LocalDate;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao dao;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeDao dao, EmployeeMapper mapper){
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateDto createDto) {

        if (createDto.fullName().isBlank()){
            throw new EmployeeException("Name can't be blank");
        }

        if(createDto.hireDate().isBefore(LocalDate.now().minusYears(18))){
            throw new EmployeeException("Employee can't be below 18");
        }

        Employee employee = mapper.fromEmployeeCreateDto(createDto);//convert dto to entity by mapper
        Employee saveEmployee = dao.save(employee);
        return mapper.toEmployeeResponse(saveEmployee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() {
        return dao.getAll().stream()
                .map(mapper::toEmployeeResponse)
//              .map(employee -> mapper.toEmployeeResponse(employee))
                .toList();
    }
}
