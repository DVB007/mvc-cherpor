package controller;

import model.dao.EmployeeDao;
import model.entities.Employee;
import view.EmployeeView;
import java.util.List;

public class EmployeeController {

    private final EmployeeDao employeeDao;
    private final EmployeeView employeeView;

    public EmployeeController(EmployeeDao employeeDao, EmployeeView employeeView){
        this.employeeDao = employeeDao;
        this.employeeView = employeeView;
    }

    public void create() {
        Employee employee = employeeView.displayEmployeeCreate();

        employeeDao.create(employee);
    }

    public void getAllEmployees() {
        List<Employee> employees = employeeDao.getAll();

        employeeView.showEmployees(employees);
    }

    public void delete(){
        Long id = employeeView.showInput();

        if(employeeDao.deleteById(id)){
            System.out.println("Delete Successfully");
        }else {
            System.out.println("Failed to deleted");
        }
    }

    public void run(){
        while (true){
            try{
                int option = employeeView.getOption();

                switch (option){
                    case  1 -> create();
                    case  2 -> getAllEmployees();
                    case  3 -> delete();
                    case  0 -> {
                        for (char ch : "Exiting...".toCharArray()){
                            Thread.sleep(200);
                            System.out.print(ch);
                        }
                    }
                }
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
