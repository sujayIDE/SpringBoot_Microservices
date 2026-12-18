package in.ashokit.repository;

import in.ashokit.mapper.EmployeeMapper;
import in.ashokit.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public List<Employee> fetAll()
    {
        String query="select * from emp";
        return jdbcTemplate.query(query,new EmployeeMapper());
    }
}
