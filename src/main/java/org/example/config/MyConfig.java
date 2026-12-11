package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"org.example"}) // Beanlarni scaning qiladi, aniqlaydi (packaging)
public class MyConfig {

}
