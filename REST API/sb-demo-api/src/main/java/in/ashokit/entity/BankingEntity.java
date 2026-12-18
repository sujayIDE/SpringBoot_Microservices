package in.ashokit.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "account_tbl")
@Data
public class BankingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @Column(unique = true, nullable = false)
    private Long accountNumber;

    @Column(nullable = false)
    private String accountHolderName;

    private String accountType;

    private double balance;

    private String accountStatus;
}
