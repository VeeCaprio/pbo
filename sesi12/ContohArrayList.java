import java.util.ArrayList;

/* =========================
   Sesi 1: Introduction to OOP
   ========================= */
class Mahasiswa {

    /* =========================
       Sesi 2: Data Type & Variable
       ========================= */
    private String nama;
    private int umur;

    /* =========================
       Sesi 4: Function & Parameter (Constructor)
       ========================= */
    public Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    /* =========================
       Sesi 5 & 6: Encapsulation
       ========================= */
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    /* =========================
       Method biasa
       ========================= */
    public void tampilkanData() {
        System.out.println("Nama: " + nama + ", Umur: " + umur);
    }
}

/* =========================
   Class Utama
   ========================= */
public class ContohArrayList {

    public static void main(String[] args) {

        /* =========================
           Sesi 7: Memory Management
           Object dibuat di heap
           ========================= */
        ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

        /* =========================
           Menambah data ke Collection
           ========================= */
        daftarMahasiswa.add(new Mahasiswa("Vramudhia", 20));
        daftarMahasiswa.add(new Mahasiswa("Egy", 21));
        daftarMahasiswa.add(new Mahasiswa("Pratama", 22));

        System.out.println("=== Data Mahasiswa ===");

        /* ==============*
