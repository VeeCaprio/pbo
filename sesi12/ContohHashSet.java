import java.util.HashSet;

public class ContohHashSet {
    public static void main(String[] args) {

        HashSet<Integer> angka = new HashSet<>();

        angka.add(10);
        angka.add(20);
        angka.add(10); // duplikat, tidak akan masuk

        System.out.println("Isi HashSet:");
        for (int a : angka) {
            System.out.println(a);
        }
    }
}
