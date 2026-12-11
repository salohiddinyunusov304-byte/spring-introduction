package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyBean2 {
    private final MyBean myBean;

    // CI - DI ni 1-turi
    //@Autowired // spring 4.1 v shart emas (faqat 1 ta constructir bolsa)
    public MyBean2(MyBean myBean) {
        this.myBean = myBean;
    }

    public void hi() {
        System.out.println("===== MyBean2 hi method is worked =====");
    }
}
