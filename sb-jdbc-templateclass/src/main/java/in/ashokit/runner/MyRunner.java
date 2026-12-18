package in.ashokit.runner;

import in.ashokit.repository.EmployeeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    EmployeeDao employeeDao;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        /*employeeDao.createTabel();*/

        /*employeeDao.saveRecord(101,"Sujay",8975132553L);*/

        /*Map<String, Object> byId = employeeDao.findById(101);
        System.out.println("Employee with id : 101");
        byId.forEach((k,v)-> System.out.println(k+"->"+v));*/

        List<Map<String, Object>> all = employeeDao.findbyAll();
        all.forEach(map->{
            map.forEach((k,v)-> System.out.println(k+"->"+v));
        });
    }
}
