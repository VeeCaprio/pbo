import java.util.Scanner;

public class Mahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("## Program Biodata Mahasiswa ##");
        System.out.println("================================");
        
        System.out.print("Nama: ");
        String nama = input.nextLine();
        
        System.out.print("NIM: ");
        String nim = input.nextLine();
        
        System.out.print("Fakultas: ");
        String fakultas = input.nextLine();
        
        System.out.print("Jurusan: ");
        String jurusan = input.nextLine();
        
        System.out.print("Kota Asal: ");
        String kotaAsal = input.nextLine();
        
        System.out.print("Alamat: ");
        String alamat = input.nextLine();
        
        System.out.println("\n# Data Mahasiswa #");
        System.out.println("==================");
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Fakultas: " + fakultas);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("Kota Asal: " + kotaAsal);
        System.out.println("Alamat: " + alamat);
    }
}
