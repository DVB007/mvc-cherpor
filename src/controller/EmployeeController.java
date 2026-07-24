package controller;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import model.service.EmployeeService;
import view.EmployeeView;

import java.util.List;

public class EmployeeController {

    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service){
        this.view = view;
        this.service = service;
    }

    public void create(){

        EmployeeCreateDto createDto = view.displayCreateRequest();

        EmployeeResponse response = service.createEmployee(createDto);

        view.displaySingleEmployee(response);

    }

    public void displayEmployees(){
        List<EmployeeResponse> employeelist = service.getAllEmployee();

        view.displayEmployeeTable(employeelist);
    }

    public void run(){
        while (true){
            int option = view.showMenuAndGetOption();

            switch (option){
                case 1 -> create();
                case 2 -> displayEmployees();
                case 0 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
            }
        }
    }


}
