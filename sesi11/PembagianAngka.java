import java.util.InputMismatchException;
import java.util.Scanner;

public class PembagianAngka {
  public static void main(String[] args) {
      Scanner input = new Scanner(System.in);


      try {
        System.out.print("Masukan angka pertama:");
        int angka1 = input.nextInt();

        System.out.print("Masukan angka kedua:");
        int angka2 = input.nextInt();

        int hasil = angka1 / angka2;

        System.out.println("Hasil pembagian: " + hasil);

      }catch (ArithmeticException e) {
        System.out.println("Error: Tidak dapat membagi dengan nol");

      }catch(InputMismatchException e){
        System.out.println("Error: Input harus berupa angka bulat!");

      }finally {
        input.close();
      }
    }
  }

