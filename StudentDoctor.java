package org.example;

public class StudentDoctor extends Doctor{
    public StudentDoctor(String name, int cabinet) {
        super(name, cabinet);
    }

    @Override
    public void writeRecipe(String recepie){
        recepie = recepie.toLowerCase();
        String newRecepie = "";

        String eng = "aeiouyaeiouy";
        String rus = "аеёиоуыэюяаеёиоуыэюя";


        for(char c: recepie.toCharArray()){
            if (eng.indexOf(c) != -1) {
                int i = eng.indexOf(c);
                newRecepie += eng.charAt(i+1);
            }else if (rus.indexOf(c) != -1) {
                int i = rus.indexOf(c);
                newRecepie += rus.charAt(i+1);
            }else{
                newRecepie += c;
            }
        }
        System.out.println(newRecepie);

    }
}
