package in.ashokit.mapper;

import in.ashokit.model.Employee;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee e=new Employee();
        e.setEmpno(rs.getInt(1));
        e.setEname(rs.getString(2));
        e.setSalary(rs.getInt(3));
        e.setDepartment(rs.getString(4));
        return e;
    }
}
