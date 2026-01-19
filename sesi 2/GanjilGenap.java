import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();
        
        if (angka % 2 == 0) {
            System.out.println(angka + " adalah genap.");
        } else {
            System.out.println(angka + " adalah ganjil.");
        }
    }
}
