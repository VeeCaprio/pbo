import java.util.Scanner;

public class ArrayIndex{
  public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int[]data ={10, 20, 30, 40, 50,};

      try{
        System.out.print("Masukan index array (0  - 4) ");
        int index = input.nextInt();

       System.out.println("Isi array pada index" + index +"adalah" + data[index]);
      }catch (ArrayIndexOutOfBoundsException e){
        System.out.println("Error: Index yang dimasukan berada di luar jangkauan array!");
        System.out.println("Index valid hanya dari 0 sampai 4.");

      }catch (Exception e) {
        System.out.println("Error: Input harus berupa angka!");

      }finally{
        input.close();
      }

      
      
  }
}