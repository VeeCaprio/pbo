import java.util.Scanner;

public class LuasLingkaranDemo {

    
    public static double luasLingkaran(double jariJari) {
        return Math.PI * jariJari * jariJari;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Masukkan jari-jari lingkaran: ");
        double jariJari = input.nextDouble();

    
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); // Bersihkan memori

        long memBefore = runtime.totalMemory() - runtime.freeMemory(); 

        long startTime = System.nanoTime();

        
        double luas = luasLingkaran(jariJari);

        long endTime = System.nanoTime();

        long memAfter = runtime.totalMemory() - runtime.freeMemory(); 
        long memUsed = memAfter - memBefore;
        long timeElapsed = endTime - startTime; 

        
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Jari-jari: " + jariJari);
        System.out.println("Luas lingkaran: " + luas);

        System.out.println("\n=== Informasi Memori ===");
        System.out.println("Sebelum: " + memBefore + " bytes");
        System.out.println("Sesudah: " + memAfter + " bytes");
        System.out.println("Memori yang digunakan: " + memUsed + " bytes");
        System.out.printf("≈ %.3f KB%n", (double) memUsed / 1024.0);
        System.out.printf("≈ %.6f MB%n", (double) memUsed / 1048576.0);

        System.out.println("\n=== Waktu Eksekusi ===");
        System.out.println("Runtime (nanoseconds): " + timeElapsed);
        System.out.printf("≈ %.6f milliseconds%n", timeElapsed / 1_000_000.0);

        input.close();
    }
}
