package org.example;

public class MyBean2 {
    private final MyBean myBean;

    public MyBean2(MyBean myBean1) {
        this.myBean = myBean1;
        System.out.println("Dependency injection");
    }

    public void hi() {
        System.out.println("===== MyBean2 hi method is worked =====");
    }
}
