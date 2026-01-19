import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Animal> daftar  =  new ArrayList<>();
        daftar.add(new Animal(3));
        daftar.add(new Cat(2));
        daftar.add(new Tiger(5));
        daftar.add(new Dog(4));
        for (Animal a : daftar) {
            a.animalSound();
    }
    }
}