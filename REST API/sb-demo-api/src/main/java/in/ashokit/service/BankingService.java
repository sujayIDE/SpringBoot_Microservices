package in.ashokit.service;

import in.ashokit.entity.BankingEntity;
import in.ashokit.repository.BankingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankingService {

    @Autowired
    private BankingRepository bankingRepository;

    public BankingEntity createAccount(BankingEntity bankingEntity)
    {
        boolean existsByAccountNumber = bankingRepository.existsByAccountNumber(bankingEntity.getAccountNumber());
        if(existsByAccountNumber){
            throw new RuntimeException("Account already exist");
        }

        return bankingRepository.save(bankingEntity);
    }

    public BankingEntity deposit(Long id,Double amount)
    {
        BankingEntity bankAccount = bankingRepository.findById(id).orElseThrow(() -> new RuntimeException("Bank account not exist"));
        bankAccount.setBalance(bankAccount.getBalance()+amount);
        return bankingRepository.save(bankAccount);
    }

    public BankingEntity withdraw(Long id,Double amount)
    {
        BankingEntity entity = bankingRepository.findById(id).orElseThrow(() -> new RuntimeException("Account Not exist"));
        entity.setBalance(entity.getBalance()-amount);
        return bankingRepository.save(entity);
    }

    public List<BankingEntity> displayAllAccount()
    {
        List<BankingEntity> all = bankingRepository.findAll();
        if(!all.isEmpty())
        {
            return all;
        }
        throw  new RuntimeException("Account not found");
    }

    public BankingEntity displayAccountById(Long id)
    {
        return bankingRepository.findById(id).orElseThrow(() -> new RuntimeException("Account by this id is not present"));
    }

    public String transferMoney(Long fromAccountId,Long toAccountId,Double amount)
    {
        if(amount==null || amount<=0)
        {
            throw new RuntimeException("Transfer amount must be greater than zero");
        }

        if (fromAccountId.equals(toAccountId)) {
            throw new RuntimeException("Cannot transfer money to the same account");
        }

        BankingEntity sender = bankingRepository.findById(fromAccountId).orElseThrow(() -> new RuntimeException("Sender account not found"));

        BankingEntity receiver = bankingRepository.findById(toAccountId).orElseThrow(() -> new RuntimeException("receiver account not found"));

        if(sender.getBalance()<amount)
        {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance()-amount);

        receiver.setBalance(receiver.getBalance()+amount);

        bankingRepository.save(sender);
        bankingRepository.save(receiver);

        return "Money transfer successfully";
    }
}
