package org.example.config;

import org.example.MyBean;
import org.example.MyBean2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig2 {

//    // DI amalga oshirish java configda
//    @Bean(name = "myBean", initMethod = "init", destroyMethod = "destroy")
//    public MyBean myBean() {
//        return new MyBean();
//    }

    @Bean
    public MyBean2 myBean2(MyBean myBean) {
        return new MyBean2(myBean);
    }
}
