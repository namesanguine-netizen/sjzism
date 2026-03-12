package org.example;

public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void doSleep(int time){
        System.out.println(this.firstName + " sleep for " + time + " hours");
        this.age = age + time/8760;
    }

    public void talk(){
        System.out.println("hi");
    }

    @Override
    public String toString(){
        return "Student {firstName = " + getFirstName() +
                ", lastName = " + getLastName() +
                ", age = "+this.age + "}";
    }

}
