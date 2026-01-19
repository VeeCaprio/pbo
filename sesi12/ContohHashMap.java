import java.util.HashMap;

public class ContohHashMap {
    public static void main(String[] args) {

        HashMap<String, Integer> nilai = new HashMap<>();

        // Menambah data
        nilai.put("Andi", 85);
        nilai.put("Budi", 90);
        nilai.put("Citra", 88);

        // Menampilkan data
        for (String key : nilai.keySet()) {
            System.out.println(key + " = " + nilai.get(key));
        }

        // Mengambil nilai tertentu
        System.out.println("Nilai Andi: " + nilai.get("Andi"));
    }
}
