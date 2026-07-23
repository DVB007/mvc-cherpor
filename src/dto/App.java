package dto;

import model.entities.Employee;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        EmployeeMapper mapper = new EmployeeMapper();
        //when user make request:
        EmployeeCreateRequest request = new EmployeeCreateRequest(
                "Koko",700.00, LocalDate.now()
        );

        //add jol database
        Employee employee = mapper.fromEmployeeCreateRequest(request);
        System.out.println(employee);
    }
}
