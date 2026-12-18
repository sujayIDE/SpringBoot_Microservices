package in.ashokit.service;

import in.ashokit.entity.LoginEntity;
import in.ashokit.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    LoginRepository loginRepository;

    public boolean authenticate(String username, String password) {
        Optional<LoginEntity> byId = loginRepository.findById(username);
        if (byId.isPresent()) {
            LoginEntity loginEntity = byId.get();
            if (loginEntity.getPassword().equals(password))
                return true;
            else
                return false;
        } else
            return false;
    }
}
