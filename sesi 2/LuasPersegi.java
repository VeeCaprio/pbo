import java.util.Scanner;

public class LuasPersegi {

    /**
     * Menghitung luas persegi.
     * @param sisi panjang sisi persegi (harus >= 0)
     * @return luas persegi (sisi * sisi)
     * @throws IllegalArgumentException jika sisi < 0
     */
    public static double hitungLuas(double sisi) {
        if (sisi < 0) {
            throw new IllegalArgumentException("Sisi tidak boleh negatif.");
        }
        return sisi * sisi;
    }

    /**
     * Menghitung keliling persegi.
     * @param sisi panjang sisi persegi (harus >= 0)
     * @return 
     * @throws IllegalArgumentException jika sisi < 0
     */
    public static double hitungKeliling(double sisi) {
        if (sisi < 0) {
            throw new IllegalArgumentException("Sisi tidak boleh negatif.");
        }
        return 4 * sisi;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Program Luas & Keliling Persegi ===");
        System.out.print("Masukkan panjang sisi (contoh: 5 atau 3.2): ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Input bukan angka. Program dihentikan.");
            scanner.close();
            return;
        }

        double sisi = scanner.nextDouble();

        try {
            double luas = hitungLuas(sisi);
            double keliling = hitungKeliling(sisi);

            System.out.println("\nHasil:");
            System.out.printf("Sisi     : %.2f%n", sisi);
            System.out.printf("Luas     : %.2f%n", luas);
            System.out.printf("Keliling : %.2f%n", keliling);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}
