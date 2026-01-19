package projek;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TiketMatch tiket = new TiketMatch();
        tribun infoTribun = null;

        while (true) {
            try {
                // INPUT NAMA 
                System.out.print("Masukkan nama: ");
                tiket.setnama(input.nextLine());

                // DAFTAR MATCH 
                System.out.println("=== Daftar Pertandingan ===");
                for (int i = 0; i < match.daftarMatch.size(); i++) {
                    match m = match.daftarMatch.get(i);
                    System.out.println((i + 1) + ". " + m.nama + " | " + m.stadion + " | Rp " + m.harga);
                }

                // PILIH MATCH 
                System.out.print("Pilih pertandingan: ");
                int pilihan = input.nextInt();

                if (pilihan < 1 || pilihan > match.daftarMatch.size()) {
                    throw new PilihanMatchException("Pilihan pertandingan tidak tersedia!");
                }

                match m = match.daftarMatch.get(pilihan - 1);
                tiket.setPertandingan(m.nama);
                tiket.setStadion(m.stadion);
                tiket.setHargaPertandingan(m.harga);

                // PILIH TRIBUN 
                System.out.println("\n=== Pilihan Tribun ===");
                System.out.println("1. VIP (+100000)");
                System.out.println("2. Reguler");
                System.out.print("Pilih tribun: ");
                int pilihTribun = input.nextInt();

                if (pilihTribun == 1) {
                    tiket.settribun("VIP");
                    tiket.setHargaTribun(100000);
                    infoTribun = new vip();
                } else if (pilihTribun == 2) {
                    tiket.settribun("Reguler");
                    tiket.setHargaTribun(0);
                    infoTribun = new reguler();
                } else {
                    throw new PilihanMatchException("Pilihan tribun tidak valid!");
                }

                // JUMLAH TIKET 
                System.out.print("Masukkan jumlah tiket: ");
                int jumlah = 0;
                int total = 0;

                try {
                    jumlah = input.nextInt();
                } catch (InputMismatchException e) {
                input.nextLine(); 
                throw new JumlahTiketException("Tiket tidak terpilih");
                }

                if (jumlah <= 0) {
                 throw new JumlahTiketException("Tiket tidak terpilih");
                }         
                total = tiket.hitungtotal(jumlah);
  
                // OUTPUT
                System.out.println("\n=== Detail Pesanan Tiket ===");
                System.out.println("Nama         : " + tiket.getnama());
                System.out.println("Pertandingan : " + tiket.getPertandingan());
                System.out.println("Venue        : " + tiket.getStadion());
                System.out.println("Tribun       : " + tiket.gettribun());
                System.out.println("Jumlah Tiket : " + jumlah);
                System.out.println("Total Bayar  : Rp " + total);
                System.out.println("Info Tambahan: " + infoTribun.info());

                break; 

            } catch (NamaKosongException |
                     PilihanMatchException |
                     JumlahTiketException e) {

                System.out.println("\nError: " + e.getMessage());
                System.out.println("Silakan ulangi input!\n");

                input.nextLine(); 
            }
        }

        input.close();
    }
}