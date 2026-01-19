package Livecode10;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> KumpulanAnimal = new ArrayList<>();
        Animal c1 = new Animal();
        Animal c2 = new Cat();
        Animal c3 = new Tiger();
        Animal c4 = new Dog();
        
        
        KumpulanAnimal.add(c1);
        KumpulanAnimal.add(c2);
        c2.setanimalAge(3);
        KumpulanAnimal.add(c3);
        c3.setanimalAge(4);
        KumpulanAnimal.add(c4);
        c4.setanimalAge(6);

    for (Animal p: KumpulanAnimal){
        p.animalSound();
        System.out.println("Berumur : " + p.getanimalAge());
    }
        
    }
    
}
    //     c1.animalSound();
    //     c2.animalSound();
    //     c2.setanimalAge(3);
    //     System.out.println("Berumur : " + c2.getanimalage());
    //     c3.animalSound();
    //     c3.setanimalAge(8);
    //     System.out.println("Berumur : " + c3.getanimalage());
    // }