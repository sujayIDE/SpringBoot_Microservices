package in.ashokit.controller;

import ch.qos.logback.core.pattern.util.RegularEscapeUtil;
import in.ashokit.entity.BankingEntity;
import in.ashokit.repository.BankingRepository;
import in.ashokit.service.BankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bank")
public class BankingController {

    @Autowired
    private BankingService bankingService;

    @PostMapping("/create")
    public ResponseEntity<BankingEntity> createAccount(@RequestBody BankingEntity bankingEntity)
    {
        BankingEntity account = bankingService.createAccount(bankingEntity);
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }

    @PostMapping("/deposit/{id}/{amount}")
    public ResponseEntity<BankingEntity> depositAmount(@PathVariable Long id, @PathVariable Double amount){
        BankingEntity deposit = bankingService.deposit(id, amount);
        return new ResponseEntity<>(deposit,HttpStatus.OK);
    }

    @PostMapping("/withdraw/{id}/{amount}")
    public ResponseEntity<BankingEntity> withdrawAmount(@PathVariable Long id,@PathVariable Double amount)
    {
        BankingEntity withdraw = bankingService.withdraw(id, amount);
        return new ResponseEntity<>(withdraw,HttpStatus.OK);
    }

    @GetMapping("/display")
    public ResponseEntity<List<BankingEntity>> displayAllAccounts()
    {
        List<BankingEntity> bankingEntities = bankingService.displayAllAccount();
        return new ResponseEntity<>(bankingEntities,HttpStatus.OK);
    }

    @GetMapping("/displayById/{id}")
    public ResponseEntity<BankingEntity> displayAccountById(@PathVariable Long id)
    {
        BankingEntity entity = bankingService.displayAccountById(id);
        return new ResponseEntity<>(entity,HttpStatus.OK);
    }

    @PostMapping("/transfer/{fromAccount}/{toAccount}/{amount}")
    public ResponseEntity<String> transferMoney(@PathVariable Long fromAccount,@PathVariable Long toAccount,@PathVariable Double amount)
    {
        String result = bankingService.transferMoney(fromAccount, toAccount, amount);
        return new ResponseEntity<>(result,HttpStatus.OK);
    }
}
