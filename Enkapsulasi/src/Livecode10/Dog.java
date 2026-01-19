package Livecode10;

public class Dog extends Animal{
    @Override
    public void animalSound(){
        System.out.println("Dog Bersuara Woof woof");
    }

    public void setanimalAge(int animalAge) {
        this.animalAge = animalAge;
    }
    public int getanimalage() {
        return animalAge;
    }
}