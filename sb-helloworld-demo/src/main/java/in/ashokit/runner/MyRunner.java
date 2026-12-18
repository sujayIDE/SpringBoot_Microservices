package in.ashokit.runner;

import in.ashokit.bean.HellowWorldBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements CommandLineRunner {

    @Autowired
    HellowWorldBean hellowWorldBean;

    public void run(String... args)
    {
       String msg= hellowWorldBean.sayHello();
        System.out.println("Message : "+msg);
    }
}
