package in.ashokit.repository;

import in.ashokit.entity.BankingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankingRepository extends JpaRepository<BankingEntity,Long> {
    boolean existsByAccountNumber(Long accountNumber);
}
