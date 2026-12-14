package in.ashokit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import in.ashokit.entity.MessageEntity;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {

}
