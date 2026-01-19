package projek;

import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


public class GUI extends JFrame {

    private JTextField txtNama, txtJumlah;
    private JComboBox<String> cbMatch, cbTribun, cbBayar;


    public GUI() {
        setTitle("Pemesanan Tiket Match");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ===== LABEL & INPUT =====
        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(20, 20, 100, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(140, 20, 200, 25);
        add(txtNama);

        JLabel lblMatch = new JLabel("Pertandingan:");
        lblMatch.setBounds(20, 60, 100, 25);
        add(lblMatch);

        cbMatch = new JComboBox<>();
        for (match m : match.daftarMatch) {
            cbMatch.addItem(m.nama);
        }
        cbMatch.setBounds(140, 60, 200, 25);
        add(cbMatch);

        JLabel lblTribun = new JLabel("Tribun:");
        lblTribun.setBounds(20, 100, 100, 25);
        add(lblTribun);

        cbTribun = new JComboBox<>(new String[]{"VIP", "Reguler"});
        cbTribun.setBounds(140, 100, 200, 25);
        add(cbTribun);

        JLabel lblJumlah = new JLabel("Jumlah Tiket:");
        lblJumlah.setBounds(20, 140, 100, 25);
        add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(140, 140, 200, 25);
        add(txtJumlah);

        JButton btnPesan = new JButton("Pesan Tiket");
        btnPesan.setBounds(140, 180, 120, 30);
        add(btnPesan);

        JButton btnData = new JButton("Lihat Pemesan");
        btnData.setBounds(140, 220, 140, 30);
        add(btnData);
        btnData.addActionListener(e -> new FrameDataPemesan());


        // BUTTON 
        btnPesan.addActionListener(e -> prosesPesan());

        setVisible(true);
    }

    class FrameTotal extends JFrame {

    public FrameTotal(TiketMatch tiket, int jumlah, int total, String metode) {

        setTitle("Detail Pembayaran");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblJudul = new JLabel("=== Detail Pesanan ===");
        lblJudul.setBounds(90, 20, 200, 25);
        add(lblJudul);

        JLabel lblNama = new JLabel("Nama: " + tiket.getnama());
        lblNama.setBounds(20, 60, 300, 25);
        add(lblNama);

        JLabel lblMatch = new JLabel("Match: " + tiket.getPertandingan());
        lblMatch.setBounds(20, 90, 300, 25);
        add(lblMatch);

        JLabel lblTribun = new JLabel("Tribun: " + tiket.gettribun());
        lblTribun.setBounds(20, 120, 300, 25);
        add(lblTribun);

        JLabel lblJumlah = new JLabel("Jumlah Tiket: " + jumlah);
        lblJumlah.setBounds(20, 150, 300, 25);
        add(lblJumlah);

        JLabel lblMetode = new JLabel("Metode Bayar: " + metode);
        lblMetode.setBounds(20, 180, 300, 25);
        add(lblMetode);

        JLabel lblTotal = new JLabel("Total Bayar: Rp " + total);
        lblTotal.setBounds(20, 210, 300, 25);
        add(lblTotal);

        JButton btnTutup = new JButton("Tutup");
        btnTutup.setBounds(120, 240, 80, 30);
        btnTutup.addActionListener(e -> dispose());
        add(btnTutup);

        setVisible(true);
        }
    }

    class FrameKonfirmasi extends JFrame {

    public FrameKonfirmasi(TiketMatch tiket, int jumlah, int total) {

        setTitle("Konfirmasi Tiket");
        setSize(350, 320);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblJudul = new JLabel("=== Konfirmasi Pesanan ===");
        lblJudul.setBounds(80, 20, 200, 25);
        add(lblJudul);

        JLabel lblNama = new JLabel("Nama: " + tiket.getnama());
        lblNama.setBounds(20, 60, 300, 25);
        add(lblNama);

        JLabel lblMatch = new JLabel("Match: " + tiket.getPertandingan());
        lblMatch.setBounds(20, 90, 300, 25);
        add(lblMatch);

        JLabel lblTribun = new JLabel("Tribun: " + tiket.gettribun());
        lblTribun.setBounds(20, 120, 300, 25);
        add(lblTribun);

        JLabel lblJumlah = new JLabel("Jumlah: " + jumlah);
        lblJumlah.setBounds(20, 150, 300, 25);
        add(lblJumlah);

        JLabel lblBayar = new JLabel("Metode Bayar:");
        lblBayar.setBounds(20, 180, 100, 25);
        add(lblBayar);

        cbBayar = new JComboBox<>(new String[]{
            "Transfer Bank",
            "QRIS",
            "Cash"
        });
        cbBayar.setBounds(130, 180, 170, 25);
        add(cbBayar);

        JButton btnLanjut = new JButton("Lanjut Bayar");
        btnLanjut.setBounds(110, 220, 120, 30);
        add(btnLanjut);

        btnLanjut.addActionListener(e -> {
            String metode = cbBayar.getSelectedItem().toString();
            simpanKeDatabase(tiket, jumlah, total, metode);
            new FrameTotal(tiket, jumlah, total, metode);
            dispose();
        });

        setVisible(true);
    }
}

    private void prosesPesan() {
        try {
            TiketMatch tiket = new TiketMatch();

            tiket.setnama(txtNama.getText());

            int index = cbMatch.getSelectedIndex();
            match m = match.daftarMatch.get(index);

            tiket.setPertandingan(m.nama);
            tiket.setStadion(m.stadion);
            tiket.setHargaPertandingan(m.harga);

            String tribun = cbTribun.getSelectedItem().toString();
            if (tribun.equals("VIP")) {
                tiket.settribun("VIP");
                tiket.setHargaTribun(100000);
            } else {
                tiket.settribun("Reguler");
                tiket.setHargaTribun(0);
            }

            int jumlah;
            String inputJumlah = txtJumlah.getText();
            if (inputJumlah == null || inputJumlah.trim().isEmpty()) {
            throw new JumlahTiketException("Tiket tidak terpilih");
            }

            try {
            jumlah = Integer.parseInt(inputJumlah);
            } catch (NumberFormatException e) {
            throw new JumlahTiketException("Tiket harus berupa angka");
            }

            if (jumlah <= 0) {
            throw new JumlahTiketException("Tiket tidak terpilih");
            }

            int total = tiket.hitungtotal(jumlah);
            new FrameKonfirmasi(tiket, jumlah, total);
           

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanKeDatabase(TiketMatch tiket, int jumlah, int total, String metode) {
        try (Connection conn = Koneksi.getConnection()){
            String sql = """
                INSERT INTO pemesanan
                (nama, pertandingan, stadion, tribun, jumlah, metode_bayar, total)
                VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tiket.getnama());
            ps.setString(2, tiket.getPertandingan());
            ps.setString(3, tiket.getStadion());
            ps.setString(4, tiket.gettribun());
            ps.setInt(5, jumlah);
            ps.setString(6, metode);
            ps.setInt(7, total);

            ps.executeUpdate();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan ke database");
        }
    }

class FrameDataPemesan extends JFrame {

    JTable table;
    DefaultTableModel model;

    public FrameDataPemesan() {
        setTitle("Data Pemesan Tiket");
        setSize(800, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Nama");
        model.addColumn("Pertandingan");
        model.addColumn("Stadion");
        model.addColumn("Tribun");
        model.addColumn("Jumlah");
        model.addColumn("Metode Bayar");
        model.addColumn("Total");

        loadData();

        add(new JScrollPane(table));
        setVisible(true);
    }

    private void loadData() {
        try (Connection conn = Koneksi.getConnection()) {

            String sql = "SELECT * FROM pemesanan";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nama"),
                    rs.getString("pertandingan"),
                    rs.getString("stadion"),
                    rs.getString("tribun"),
                    rs.getInt("jumlah"),
                    rs.getString("metode_bayar"),
                    rs.getInt("total")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data pemesan");
        }
    }
}

    public static void main(String[] args) {
        new GUI();
    }
}