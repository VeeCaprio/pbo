class Dog extends Animal {

    Dog(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Anjing itu bersuara: guguggg. Umur: " + umur);
    }
}
