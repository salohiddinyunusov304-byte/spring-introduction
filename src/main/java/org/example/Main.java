package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/// Ioc Container - 2 ta vazifa
// 1-Maxsus classlardn maxsus obyekt olish (Ioc)
// 2-Maxsus objectlarni bog'lash (DI)
public class Main {
    public static void main(String[] args) {
        /// Wu bn ixtiyori joyda object yaratmadan myBean dan foydalanib ketsak bolaveradi
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ioc-settings.xml"); // IoC container
        MyBean myBean = context.getBean(MyBean.class); // Maxsus classdan maxsus object
        myBean.hi();

        MyBean2 myBean2 = context.getBean(MyBean2.class);
        myBean2.hi();

        Person person = context.getBean(Person.class);
        System.out.println(person);

        BaseDao baseDao = context.getBean(BaseDao.class);
        System.out.println(baseDao);

        context.close(); // barcha bean lar kill qilinadi

    }
}