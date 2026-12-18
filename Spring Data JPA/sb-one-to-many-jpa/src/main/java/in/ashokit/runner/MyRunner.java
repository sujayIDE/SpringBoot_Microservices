package in.ashokit.runner;

import in.ashokit.entity.CustomerEntity;
import in.ashokit.entity.OrderEntity;
import in.ashokit.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        saveCustomer();
        System.out.println("==============================");
        fetchCustomerById(1);
    }

    private void saveCustomer()
    {
        CustomerEntity customerEntity=new CustomerEntity();
        customerEntity.setCustomer_name("Sujay");
        customerEntity.setCustomer_email("sujay@gmail.com");

        OrderEntity orderEntity1=new OrderEntity();
        orderEntity1.setOrder_date(LocalDate.now());
        orderEntity1.setStatus("Shipped");

        OrderEntity orderEntity2=new OrderEntity();
        orderEntity2.setOrder_date(LocalDate.now());
        orderEntity2.setStatus("Packed");

        OrderEntity orderEntity3=new OrderEntity();
        orderEntity3.setOrder_date(LocalDate.now());
        orderEntity3.setStatus("Delivered");

        List<OrderEntity> orderEntityList= List.of(orderEntity1,orderEntity2,orderEntity3);
        customerEntity.setOrderEntityList(orderEntityList);
        customerRepository.save(customerEntity);
    }

    public void fetchCustomerById(Integer id)
    {
        Optional<CustomerEntity> byId = customerRepository.findById(id);
        byId.ifPresent(e->{
            System.out.println(e.getCustomer_id());
            System.out.println(e.getCustomer_name());
            System.out.println(e.getCustomer_email());
            System.out.println(e.getOrderEntityList());
        });
    }
}
