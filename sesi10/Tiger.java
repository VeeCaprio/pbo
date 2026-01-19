
class Tiger extends Animal {

    Tiger(int umur) {
        super(umur);
    }

    @Override
    void animalSound() {
        System.out.println("Macan itu bersuara: rawrr. Umur: " + umur);
    }
}
