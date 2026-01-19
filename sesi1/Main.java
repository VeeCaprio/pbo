class HitungLingkaran {

    private double jariJari;

    public HitungLingkaran(double jariJari) {
        this.jariR = jariJari;
    }

    public double hitungLuas() {
        return Math.PI * jariR * jariR;
    }

    public double hitungKeliling() {
        return 2 * Math.PI * jariR;
    }

    public void tampilkanHasil() {
        System.out.println("Jari-jari   : " + jariR);
        System.out.println("Luas        : " + hitungLuas());
        System.out.println("Keliling    : " + hitungKeliling());
    }
}

public class Main {
    public static void main(String[] args) {

        HitungLingkaran lingkaran = new HitungLingkaran(10); // contoh jari-jari = 10
        lingka
