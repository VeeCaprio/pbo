import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah bilangan: ");
        int jumlah = input.nextInt();
        int[] bilangan = new int[jumlah];
        
        System.out.println("Masukkan bilangan-bilangan:");
        for (int i = 0; i < jumlah; i++) {
            bilangan[i] = input.nextInt();
        }
        
        int terbesar = bilangan[0];
        for (int i = 1; i < jumlah; i++) {
            if (bilangan[i] > terbesar) {
                terbesar = bilangan[i];
            }
        }
        
        System.out.println("Bilangan terbesar adalah: " + terbesar);
    }
}
