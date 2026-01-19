class Mahasiswa {

private String nama;
private int umur;

```

public void setNama(String nama) {
    this.nama = nama;
}

public void setUmur(int umur) {
    if (umur > 0) {
        this.umur = umur;
    } else {
        System.out.println("Umur tidak boleh negatif!");
    }
}


public String getNama() {
    return nama;
}

public int getUmur() {
    return umur;
}
```

}


public class EncapsulationDemo {
public static void main(String[] args) {
Mahasiswa mhs = new Mahasiswa();

```
    
    mhs.setNama("Rama");
    mhs.setUmur(20);

    
    System.out.println("Nama Mahasiswa: " + mhs.getNama());
    System.out.println("Umur Mahasiswa: " + mhs.getUmur());
}
```

}
