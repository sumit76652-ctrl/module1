package com.codingshuttle.anuj.module1introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

//@Component
//@Service
//@Repository
public class PaymentService {


    public void pay(){
        System.out.println("paying");
    }

    @PostConstruct
    public void afterInitaaa(){
        System.out.println("before paying");
    }

    @PreDestroy

    public void beforeDestroyaa(){
        System.out.println("After payment is done ");
    }
}
