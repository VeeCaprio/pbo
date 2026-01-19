import java.util.ArrayList;
import java.util.List;

class Animal {
    int umur;

    Animal(int umur) {
        this.umur = umur;
    }

    void animalSound() {
        System.out.println("Hewan itu membuat suara");
    }
}

class Cat extends Animal {
    Cat(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Kucing itu bersuara: meoww. Umur: " + umur);
    }
}

class Tiger extends Animal {
    Tiger(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Macan itu bersuara: rawrr. Umur: " + umur);
    }
}

class Dog extends Animal {
    Dog(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Anjing itu bersuara: guguggg. Umur: " + umur);
    }
}

public class Main1 {
    public static void main(String[] args) {

        
       List<Animal> daftar = new ArrayList<>();
       daftar.add(new Animal(3));
        daftar.add(new Cat(2));
        daftar.add(new Tiger(5));
        daftar.add(new Dog(4));
        for (Animal a : daftar) {
            a.animalSound();
        }
    }
}
