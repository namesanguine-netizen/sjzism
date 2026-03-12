package org.example;

public class Student extends Person implements SausageLover  {

    private String group;
    private int number;
    boolean isFullTime;

    public Student(String firstName, String lastName, int age, String group, int number, boolean isFullTime) {
        super(firstName, lastName, age);
        this.group = group;
        this.number = number;
        this.isFullTime = isFullTime;
    }

    public String getGroup() {
        return group;
    }

    public int getNumber() {
        return number;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void goToUniversity(String university){
        System.out.println("Student " + getFirstName() + " go to " + university);
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    @Override
    public void eatSausage (int count) {
        System.out.println("Student lopaet " + count + " sausages");
    }

    @Override
    public String toString(){
        return "Student {firstName = " + getFirstName() +
                ", lastName = " + getLastName() +
                ", group = "+this.group +
                ", number = " + this.number +
                ", isFullTime = " + this.isFullTime + "}";
    }

    @Override
    public void talk(){
        System.out.println("Hi");
    }
}
