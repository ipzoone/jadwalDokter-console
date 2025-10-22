package App;
import java.util.ArrayList;

public class Klinik {
    private ArrayList<Dokter> daftarDokter = new ArrayList<>();

    public void tambahDokter(String nama, String spesialis, String hari, String jamMulai, String jamSelesai) {
        Dokter d = new Dokter(nama, spesialis, hari, jamMulai, jamSelesai);
        daftarDokter.add(d);
        System.out.println("Data dokter berhasil ditambahkan!\n");
    }

    public boolean hapusDokter(String namaDokter) {
        for (int i = 0; i < daftarDokter.size(); i++) {
            if (daftarDokter.get(i).getNama().equalsIgnoreCase(namaDokter)) {
                daftarDokter.remove(i);
                System.out.println("Data dokter berhasil dihapus!\n");
                return true;
            }
        }
        System.out.println("Nama dokter tidak ditemukan.\n");
        return false;
    }

    public boolean editJadwal(String namaDokter, String hariBaru, String jamMulaiBaru, String jamSelesaiBaru) {
        for (Dokter d : daftarDokter) {
            if (d.getNama().equalsIgnoreCase(namaDokter)) {
                d.editJadwal(hariBaru, jamMulaiBaru, jamSelesaiBaru);
                System.out.println("Jadwal dokter berhasil diperbarui!\n");
                return true;
            }
        }
        System.out.println("Nama dokter tidak ditemukan.\n");
        return false;
    }

    public void tampilkanSemuaDokter() {
        if (daftarDokter.isEmpty()) {
            System.out.println("Belum ada data dokter yang terdaftar.\n");
            return;
        }
        for (Dokter d : daftarDokter) {
            d.tampilkanInfo();
        }
    }

    public void cariDokterBerdasarkanHari(String hari) {
        boolean ditemukan = false;
        for (Dokter d : daftarDokter) {
            if (d.getHariPraktik().equalsIgnoreCase(hari)) {
                d.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada dokter yang praktik pada hari " + hari + ".\n");
        }
    }
}
