import java.util.Scanner;

public class BacaAngkaThrows {
    static int bacaAngka() throws NumberFormatException {
        Scanner input = new Scanner(System.in);
        String data = input.nextLine();
        input.close(); 
        return Integer.parseInt(data);
    }

    public static void main(String[] args) {
        try {
            int hasil = bacaAngka();
            System.out.println("Angka yang anda masukan: " + hasil);
        } catch (NumberFormatException e) {
            System.out.println("Error: Input harus berupa angka integer yang valid!");
        }
    }
}
