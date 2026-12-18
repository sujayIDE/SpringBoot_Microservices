package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "login_tbl")
@Setter
@Getter
public class LoginEntity {
    @Id
    private String username;
    private String password;
}
