package projek;

import java.util.*;

//Throw

class NamaKosongException extends Exception {
    public NamaKosongException(String pesan) {
        super(pesan);
    }
}

class PilihanMatchException extends Exception {
    public PilihanMatchException(String pesan) {
        super(pesan);
    }
}

class JumlahTiketException extends Exception {
    public JumlahTiketException(String pesan) {
        super(pesan);
    }
}

//Encapsul
class pembeli {
    private String nama;

    public String getnama() {
        return nama;
    }

    public void setnama(String nama) throws NamaKosongException {
        if (nama == null || nama.trim().isEmpty()) {
            throw new NamaKosongException("Nama tidak boleh kosong!");
        }
        this.nama = nama;
    }
}


class match {
    String nama;
    String stadion;
    int harga;

    match(String nama, String stadion, int harga) {
        this.nama = nama;
        this.stadion = stadion;
        this.harga = harga;
    }

    //Java Collection
    static ArrayList<match> daftarMatch = new ArrayList<>();

    static {
        daftarMatch.add(new match("Indonesia vs Malaysia", "Stadion A", 150000));
        daftarMatch.add(new match("Arab Saudi vs Jepang", "Stadion B", 150000));
        daftarMatch.add(new match("Indonesia vs Portugal", "Stadion C", 125000));
        daftarMatch.add(new match("Thailand vs Vietnam", "Stadion D", 100000));
    }
}

//inheritance
class tiket extends pembeli {
    private String tribun;
    private int hargaTribun;

    public String gettribun() {
        return tribun;
    }

    public int getHargaTribun() {
        return hargaTribun;
    }

    public void settribun(String tribun) {
        this.tribun = tribun;
    }

    public void setHargaTribun(int hargaTribun) {
        this.hargaTribun = hargaTribun;
    }
}


class TiketMatch extends tiket {
    private String pertandingan;
    private String stadion;
    private int hargaPertandingan;

    public String getPertandingan() {
        return pertandingan;
    }

    public String getStadion() {
        return stadion;
    }

    public int getHargaPertandingan() {
        return hargaPertandingan;
    }

    public void setPertandingan(String pertandingan) {
        this.pertandingan = pertandingan;
    }

    public void setStadion(String stadion) {
        this.stadion = stadion;
    }

    public void setHargaPertandingan(int hargaPertandingan) {
        this.hargaPertandingan = hargaPertandingan;
    }

    public int hitungtotal(int jumlah) {
        return (hargaPertandingan + getHargaTribun()) * jumlah;
    }
}


class tribun {
    public String info() {
        return "Tribun tidak ditemukan";
    }
}

//polymorphism
class vip extends tribun {
    @Override
    public String info() {
        return "(VIP+) Free Coca Cola";
    }
}

class reguler extends tribun {
    @Override
    public String info() {
        return "Regular Seat";
    }
}