package App;
public class Jadwal {
    public String hari;
    public String jamMulai;
    public String jamSelesai;

    public Jadwal(String hari, String jamMulai, String jamSelesai) {
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public void setJadwal(String hari, String jamMulai, String jamSelesai) {
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public String getHari() {
        return hari;
    }

    public void tampilkanJadwal() {
        System.out.println("Hari: " + hari + " | Jam: " + jamMulai + " - " + jamSelesai);
    }
}

