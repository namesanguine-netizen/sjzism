package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world! It's Practical 3.");
        /** Task 1
        Cat cat = new Cat("cat", "1");
        Animal anim = new Cat("cat", "2");
        Student student = new Student("Adolf", "Ilasov", 68, "QQQQ-02-98", 1, false);

        cat.doSound();
        cat.scratch();
        anim.doSound();
        student.goToUniversity("Mirea");
        cat.eatSausage(2);
        student.eatSausage(10);
         */

        /*
        Person p = new Person("Alx","Bob", 10);
        Student student = new Student("Alx", "Bob", 8, "QQQQ-02-98", 1, false);
        p.talk();
        System.out.println(student);
        System.out.println(p);


        MFC mfc = new MFC("ул. Пушкина");
        mfc.setOperatorsCount(10);
        mfc.changePersonParams(p);
        mfc.changePersonParams(student);
        System.out.println("11");
        */

        Doctor doctor = new Doctor("A", 10);
        WitchDoctor d1 = new WitchDoctor("B", 0);
        StudentDoctor d2 = new StudentDoctor("C", 99);

        doctor.writeRecipe("гексагидрофуфломицин");
        d1.writeRecipe("гексагидрофуфломицин");
        d2.writeRecipe("гексагидрофуфломицин");



    }
}