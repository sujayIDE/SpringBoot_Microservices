package in.ashokit.runner;

import in.ashokit.model.Employee;
import in.ashokit.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<Employee> employeeList=employeeRepository.fetAll();
        for(Employee e:employeeList)
        {
            System.out.println(e);
        }
    }
}
