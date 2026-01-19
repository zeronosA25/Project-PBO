package Livecode10;

public class Animal {
    protected int animalAge  ;

    public void animalSound(){
        System.out.println("Hewan ini bersuara");
    }
    public void setanimalAge(int animalAge) {
        this.animalAge = animalAge;
    }
    public int getanimalAge(){
        return animalAge;
    }
}
