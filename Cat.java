package org.example;

public class Cat extends Animal implements SausageLover {
    private String breed;

    public Cat(String title, String bread) {
        super(title);
        this.breed = breed;
    }

    public void scratch() {
        System.out.println("АЙ");
    }
    @Override
    public void doSound() {
        System.out.println("meoy");
    }

    @Override
    public void eatSausage(int count) {
        System.out.println(getTitle()+" eat "+count+" sousages");
    }

}
