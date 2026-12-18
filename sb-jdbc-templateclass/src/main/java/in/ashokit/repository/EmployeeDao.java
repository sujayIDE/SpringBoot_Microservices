package in.ashokit.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class EmployeeDao {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void createTabel()
    {
        String query="create table custome (user_id int primary key, user_name varchar(40), user_phno int)";
        jdbcTemplate.execute(query);
        System.out.println("Table is created");
    }

    public void saveRecord(int user_id,String user_name,Long user_phno)
    {
        String query="insert into customer values(?,?,?)";
        int count = jdbcTemplate.update(query,user_id,user_name,user_phno);
        System.out.println("Record inserted : "+count);
    }

    public Map<String,Object> findById(int user_id){
        String query="select * from customer where user_id=?";
        return jdbcTemplate.queryForMap(query,user_id);
    }

    public List<Map<String,Object>> findbyAll()
    {
        String query="select * from customer";
         return jdbcTemplate.queryForList(query);
    }

    
}
