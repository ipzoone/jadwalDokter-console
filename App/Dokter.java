package App;
public class Dokter {
    public String nama;
    public String spesialis;
    public Jadwal jadwal;

    public Dokter(String nama, String spesialis, String hari, String jamMulai, String jamSelesai) {
        this.nama = nama;
        this.spesialis = spesialis;
        this.jadwal = new Jadwal(hari, jamMulai, jamSelesai);
    }

    public String getNama() {
        return nama;
    }

    public String getHariPraktik() {
        return jadwal.getHari();
    }

    public void editJadwal(String hariBaru, String jamMulaiBaru, String jamSelesaiBaru) {
        jadwal.setJadwal(hariBaru, jamMulaiBaru, jamSelesaiBaru);
    }

    public void tampilkanInfo() {
        System.out.println("========================================");
        System.out.println("Nama Dokter   : " + nama);
        System.out.println("Spesialis     : " + spesialis);
        System.out.print("Jadwal Praktik: ");
        jadwal.tampilkanJadwal();
        System.out.println("========================================");
    }
}
