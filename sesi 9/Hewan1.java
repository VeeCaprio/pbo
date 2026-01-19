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

public class Main {
    public static void main(String[] args) {

        Animal a1 = new Animal(3);
        Animal a2 = new Cat(2);
        Animal a3 = new Tiger(5);
        Animal a4 = new Dog(4);

        a1.animalSound();
        a2.animalSound();
        a3.animalSound();
        a4.animalSound();
    }
}
