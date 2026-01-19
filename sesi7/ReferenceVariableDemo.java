class ReferenceVariable {

    private String name;

    public ReferenceVariable(String name) {
        this.name = name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void showName() {
        System.out.println("Nama object: " + name);
    }
}

public class ReferenceVariableDemo {
    public static void main(String[] args) {

        // Membuat objek
        ReferenceVariable obj1 = new ReferenceVariable("Objek Pertama");

        // Reference variable kedua yang menunjuk ke objek yang sama
        ReferenceVariable obj2 = obj1;

        System.out.println("=== Sebelum perubahan ===");
        obj1.showName();
        obj2.showName();

        // Mengubah nilai lewat referensi kedua
        obj2.setName("Objek Setelah Diubah");

        System.out.println("\n=== Setelah perubahan (obj1 & obj2 tetap menunjuk objek sama) ===");
        obj1.showName();
        obj2.showName();

        // Membuktikan bahwa referensinya sama
        System.out.println("\nApakah obj1 dan obj2 adalah objek yang sama? " + (obj1 == obj2));
    }
}
