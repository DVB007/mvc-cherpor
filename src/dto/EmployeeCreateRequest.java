package dto;

import java.time.LocalDate;

public record EmployeeCreateRequest (

        String name,
        Double salary,
        LocalDate hireDate
){

}
