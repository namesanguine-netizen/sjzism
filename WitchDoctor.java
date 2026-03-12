package org.example;

public class WitchDoctor extends Doctor{
    public WitchDoctor(String name, int cabinet) {
        super(name, cabinet);
    }

    @Override
    public void writeRecipe(String recipe){
        String newRecipe = "";
        recipe = recipe.toLowerCase();
        for(int i = 0; i < recipe.length(); i++){
            char c = recipe.charAt(i);
            newRecipe = c + newRecipe;
        }
        System.out.println(newRecipe);

    }
}
