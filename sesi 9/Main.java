class BangunDatar1 {
    public double luas() {
        return 0;
    }
}

class Persegi extends BangunDatar1 {
    double sisi;

    public Persegi(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

class Lingkaran extends BangunDatar1 {
    double radius;

    public Lingkaran(double radius) {
        this.radius = radius;
    }

    @Override
    public double luas() {
        return 3.14 * radius * radius;
    }
}

class Segitiga extends BangunDatar1 {
    double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

public class Main {
    public static void main(String[] args) {
        BangunDatar1 persegi = new Persegi(5);
        BangunDatar1 lingkaran = new Lingkaran(7);
        BangunDatar1 segitiga = new Segitiga(4, 6);

        System.out.println("Luas Persegi: " + persegi.luas());
        System.out.println("Luas Lingkaran: " + lingkaran.luas());
        System.out.println("Luas Segitiga: " + segitiga.luas());
    }
}
