class Cat extends Animal {

    Cat(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Kucing itu bersuara: meoww. Umur: " + umur);
    }
}
