public class MemoryManager {

    private int totalMemory;
    private int usedMemory;

    public MemoryManager(int totalMemory) {
        this.totalMemory = totalMemory;
        this.usedMemory = 0;
    }

    // Alokasi memori
    public boolean allocate(int size) {
        if (usedMemory + size <= totalMemory) {
            usedMemory += size;
            System.out.println(size + "MB berhasil dialokasikan.");
            return true;
        } else {
            System.out.println("Gagal mengalokasikan " + size + "MB. Memori tidak cukup!");
            return false;
        }
    }

    // Dealokasi memori
    public void free(int size) {
        if (size <= usedMemory) {
            usedMemory -= size;
            System.out.println(size + "MB berhasil dibebaskan.");
        } else {
            System.out.println("Error: membebaskan l
