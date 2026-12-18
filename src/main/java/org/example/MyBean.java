package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component // Maxsus class deb elon qilish
public class MyBean {

    public void hi() {
        System.out.println("===== MyBean hi method is worked =====");
    }

    @PostConstruct
    private void init() {
        System.out.println("MyBean initialied.....");
    }

    @PreDestroy
    private void destroy() {
        System.out.println("MyBean destroyed.....");
    }
}
