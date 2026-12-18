package org.example;

import org.example.config.MainMyConfig;
import org.example.config.MyConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/// Ioc Container - 2 ta vazifa
// 1-Maxsus classlardn maxsus obyekt olish (Ioc)
// 2-Maxsus objectlarni bog'lash (DI)
public class Main {
    public static void main(String[] args) {
        /// Wu bn ixtiyori joyda object yaratmadan myBean dan foydalanib ketsak bolaveradi
//        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class); // IoC container

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MainMyConfig.class); // IoC container


        MyBean myBean = context.getBean(MyBean.class); // Maxsus classdan maxsus object
        myBean.hi();

        MyBean2 myBean2 = context.getBean(MyBean2.class);
        myBean2.hi();

        Person person = context.getBean(Person.class);
        System.out.println(person);



        context.close();

    }
}