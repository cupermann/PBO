package projek;

public class TestKoneksi {
    public static void main(String[] args) {
        if (Koneksi.getConnection() != null) {
            System.out.println("Koneksi ke database BERHASIL");
        } else {
            System.out.println("Koneksi GAGAL");
        }
    }
}
