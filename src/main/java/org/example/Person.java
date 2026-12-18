package org.example;

import java.util.List;

public class Person {
    private String fullName;
    private Integer age;
    private List<String> nickNames;

    public Person(String fullName, Integer age) {
        this.fullName = fullName;
        this.age = age;
    }

    public static Person getInstance() {
        return new Person();
    }

    private Person() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public List<String> getNickNames() {
        return nickNames;
    }

    public void setNickNames(List<String> nickNames) {
        this.nickNames = nickNames;
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                ", nickNames=" + nickNames +
                '}';
    }

    private void init() {
        System.out.println("Person :: initialized");
    }

    private void destroy() {
        System.out.println("Person :: destroyed");
    }
}
