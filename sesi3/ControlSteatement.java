import java.util.Scanner;

class ControlStatementDemo {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

```
    
    System.out.print("Masukkan angka: ");
    int angka = input.nextInt();

    if (angka > 0) {
        System.out.println("Angka positif");
    } else if (angka < 0) {
        System.out.println("Angka negatif");
    } else {
        System.out.println("Angka nol");
    }

    
    System.out.print("Masukkan hari (1–3): ");
    int hari = input.nextInt();

    switch (hari) {
        case 1:
            System.out.println("Hari Senin");
            break;
        case 2:
            System.out.println("Hari Selasa");
            break;
        case 3:
            System.out.println("Hari Rabu");
            break;
        default:
            System.out.println("Hari tidak valid");
    }

    
    System.out.println("Perulangan FOR dari 1 sampai 5:");
    for (int i = 1; i <= 5; i++) {
        System.out.println("i = " + i);
    }

    
    System.out.println("Perulangan WHILE dari 1 sampai 3:");
    int j = 1;
    while (j <= 3) {
        System.out.println("j = " + j);
        j++;
    }

    
    System.out.println("Perulangan DO-WHILE dari 1 sampai 3:");
    int k = 1;
    do {
        System.out.println("k = " + k);
        k++;
    } while (k <= 3);

    input.close();
}
```

}
