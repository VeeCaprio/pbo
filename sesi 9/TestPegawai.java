class Pegawai {
    protected String nama;
    protected double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }
}

class PegawaiTetap extends Pegawai {
    private double tunjangan;

    public PegawaiTetap(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjangan;
    }
}

class PegawaiKontrak extends Pegawai {
    private double bonusPerProyek;
    private int jumlahProyek;

    public PegawaiKontrak(String nama, double gajiPokok, double bonusPerProyek, int jumlahProyek) {
        super(nama, gajiPokok);
        this.bonusPerProyek = bonusPerProyek;
        this.jumlahProyek = jumlahProyek;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (bonusPerProyek * jumlahProyek);
    }
}

class TestPegawai {   // <-- class ini akan dijalankan
    public static void main(String[] args) {

        Pegawai pegawaiBiasa = new Pegawai("Andi", 5000000);
        PegawaiTetap pegawaiTetap = new PegawaiTetap("Budi", 5000000, 1000000);
        PegawaiKontrak pegawaiKontrak = new PegawaiKontrak("Cici", 5000000, 500000, 3);

        System.out.println("Gaji Pegawai Biasa: " + pegawaiBiasa.hitungGaji());
        System.out.println("Gaji Pegawai Tetap: " + pegawaiTetap.hitungGaji());
        System.out.println("Gaji Pegawai Kontrak: " + pegawaiKontrak.hitungGaji());
    }
}
