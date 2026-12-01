package com.springdatajpa.demo.Service;


import com.springdatajpa.demo.entity.EmployeesEntity;
import com.springdatajpa.demo.repo.EmployeesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmployeesService {

    @Autowired
   private EmployeesRepo employeesRepo;

   public EmployeesEntity employees(String EmployeesName, String dep, double salary){

          EmployeesEntity empo = new EmployeesEntity();
          empo.setEmployeesName(EmployeesName);
          empo.setDep(dep);
          empo.setSalary(salary);
       return employeesRepo.save(empo);
   }



    public EmployeesEntity updateEmployee(int EmployeesId, String EmployeesName, String dep, double salary) {

        EmployeesEntity employee = employeesRepo.findById(EmployeesId).orElseThrow(() ->
                        new RuntimeException("Employee not found: " + EmployeesId));

        employee.setEmployeesName(EmployeesName);
        employee.setDep(dep);
        employee.setSalary(salary);

        return employeesRepo.save(employee);
    }

}
