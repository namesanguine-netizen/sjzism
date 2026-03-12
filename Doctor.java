package org.example;

public class Doctor {
    private String name;
    private int cabinet;

    public Doctor(String name, int cabinet) {
        this.name = name;
        this.cabinet = cabinet;
    }

    public String getName() {
        return name;
    }

    public int getCabinet() {
        return cabinet;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCabinet(int cabinet) {
        this.cabinet = cabinet;
    }

    public void writeRecipe(String recipe){
        System.out.println("Recipe: " + recipe);
    }
}
