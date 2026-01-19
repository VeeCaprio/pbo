import java.util.LinkedList;
import java.util.Queue;

public class ContohQueue {
    public static void main(String[] args) {

        Queue<String> antrian = new LinkedList<>();

        antrian.add("A");
        antrian.add("B");
        antrian.add("C");

        System.out.println("Antrian: " + antrian);

        // Mengambil dan menghapus data pertama
        System.out.println("Dipanggil: " + antrian.poll());

        System.out.println("Sisa antrian: " + antrian);
    }
}
