package org.example.config;

import org.example.MyBean;
import org.example.MyBean2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {

    // DI amalga oshirish java configda
    @Bean
    public MyBean myBean() {
        return new MyBean();
    }

    @Bean
    public MyBean2 myBean2(MyBean myBean) {
        return new MyBean2(myBean);
    }
}
