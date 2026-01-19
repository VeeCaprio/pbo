import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;


class MenuDasar {
    protected String nama;

    public MenuDasar(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}


class Menu extends MenuDasar {
    protected double harga;

    public Menu(String nama, double harga) {
        super(nama);
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }
}


class MenuSpesial extends Menu {
    private double diskon;

    public MenuSpesial(String nama, double harga, double diskon) {
        super(nama, harga);
        this.diskon = diskon;
    }

    @Override
    public double getHarga() {
        return harga - (harga * diskon / 100);
    }
}


class MenuMinuman extends Menu {

    public MenuMinuman(String nama, double harga) {
        super(nama, harga);
    }

    public double getHargaByUkuran(String ukuran) {
        if (ukuran.equalsIgnoreCase("Medium")) return harga + 2000;
        if (ukuran.equalsIgnoreCase("Large")) return harga + 4000;
        return harga; 
    }
}


public class KasirRestoranGUI extends JFrame {

    ArrayList<Menu> daftarMenu = new ArrayList<>();

    JComboBox<String> comboMenu;
    JComboBox<String> comboUkuran;
    JTextField txtJumlah, txtBayar;
    JTextArea areaStruk;
    JLabel lblTotal;

    double totalAkhir = 0;

    public KasirRestoranGUI() {
        setTitle("Kasir Hyung Resto");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inisialisasiMenu();
        initKomponen();

        setVisible(true);
    }

    void inisialisasiMenu() {
        daftarMenu.add(new Menu("Nasi Goreng", 20000));
        daftarMenu.add(new Menu("Mie Ayam", 15000));
        daftarMenu.add(new MenuSpesial("Ayam Bakar Spesial", 30000, 10));
        daftarMenu.add(new MenuMinuman("Es Teh", 5000));
        daftarMenu.add(new MenuMinuman("Kopi Susu", 8000));
    }

   
    void initKomponen() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblJudul = new JLabel("KASIR HYUNG RESTO", JLabel.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblJudul, BorderLayout.NORTH);

       
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Pesanan"));

        comboMenu = new JComboBox<>();
        for (Menu m : daftarMenu) comboMenu.addItem(m.getNama());

        comboUkuran = new JComboBox<>(new String[]{"Small", "Medium", "Large"});
        comboUkuran.setEnabled(false);

        txtJumlah = new JTextField();

        JButton btnTambah = new JButton("Tambah");

        panelInput.add(new JLabel("Menu"));
        panelInput.add(comboMenu);
        panelInput.add(new JLabel("Jumlah"));
        panelInput.add(txtJumlah);
        panelInput.add(new JLabel("Ukuran"));
        panelInput.add(comboUkuran);
        panelInput.add(new JLabel(""));
        panelInput.add(btnTambah);

        add(panelInput, BorderLayout.WEST);

        
        areaStruk = new JTextArea();
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(areaStruk), BorderLayout.CENTER);

        
        JPanel panelBayar = new JPanel(new GridLayout(3, 2, 10, 10));
        panelBayar.setBorder(BorderFactory.createTitledBorder("Pembayaran"));

        lblTotal = new JLabel("Rp 0");
        txtBayar = new JTextField();
        JButton btnBayar = new JButton("Bayar");

        panelBayar.add(new JLabel("Total Bayar"));
        panelBayar.add(lblTotal);
        panelBayar.add(new JLabel("Uang Bayar"));
        panelBayar.add(txtBayar);
        panelBayar.add(new JLabel(""));
        panelBayar.add(btnBayar);

        add(panelBayar, BorderLayout.SOUTH);

        
        comboMenu.addActionListener(e -> cekMenu());
        btnTambah.addActionListener(e -> tambahPesanan());
        btnBayar.addActionListener(e -> bayar());
    }

   
    void cekMenu() {
        Menu menu = daftarMenu.get(comboMenu.getSelectedIndex());
        comboUkuran.setEnabled(menu instanceof MenuMinuman);
    }

   
    void tambahPesanan() {
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText());
            Menu menu = daftarMenu.get(comboMenu.getSelectedIndex());

            double hargaSatuan;
            String ukuran = "-";

            if (menu instanceof MenuMinuman) {
                ukuran = comboUkuran.getSelectedItem().toString();
                hargaSatuan = ((MenuMinuman) menu).getHargaByUkuran(ukuran);
            } else {
                hargaSatuan = menu.getHarga();
            }

            double subtotal = hargaSatuan * jumlah;
            totalAkhir += subtotal;

            areaStruk.append(
                menu.getNama() + " (" + ukuran + ") x" + jumlah +
                " = Rp " + subtotal + "\n"
            );

            lblTotal.setText("Rp " + totalAkhir);
            txtJumlah.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Jumlah harus angka!");
        }
    }

    
    void bayar() {
        try {
            double bayar = Double.parseDouble(txtBayar.getText());

            if (bayar < totalAkhir) {
                JOptionPane.showMessageDialog(this, "Uang tidak cukup!");
                return;
            }

            double kembalian = bayar - totalAkhir;

            JOptionPane.showMessageDialog(this,
                "Total : Rp " + totalAkhir +
                "\nBayar : Rp " + bayar +
                "\nKembalian : Rp " + kembalian
            );

            areaStruk.setText("");
            totalAkhir = 0;
            lblTotal.setText("Rp 0");
            txtBayar.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Uang harus angka!");
        }
    }

    public static void main(String[] args) {
        new KasirRestoranGUI();
    }
}
