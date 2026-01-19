package Pertemuan10;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> kumpulanAnimal = new ArrayList<Animal>();
        Animal a1 = new Animal();
        Animal a2 = new Cat();
        Animal a3 = new Tiger();
        Animal a4 = new Dog();

        kumpulanAnimal.add(a1);
        kumpulanAnimal.add(a2);
        kumpulanAnimal.add(a3);
        kumpulanAnimal.add(a4);
        
        for (Animal p: kumpulanAnimal){
            p.animalSound();
        }

    }
    
}
