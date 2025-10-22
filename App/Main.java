package App;
import java.util.Scanner;
public class Main {
    private Klinik klinik = new Klinik();
    private Scanner input = new Scanner(System.in);

    public void tampilkanMenu() {
        System.out.println("===== SISTEM PENJADWALAN DOKTER KLINIK =====");
        System.out.println("[1.] Tambah Dokter");
        System.out.println("[2.] Hapus Dokter");
        System.out.println("[3.] Edit Jadwal Dokter");
        System.out.println("[4.] Tampilkan Semua Dokter");
        System.out.println("[5.] Cari Dokter Berdasarkan Hari");
        System.out.println("[6.] Keluar");
        System.out.print("Pilih menu: ");
    }

    public void jalankanMenu() {
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = input.nextInt();
            input.nextLine(); // clear buffer

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Masukkan nama dokter: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan spesialis: ");
                    String spesialis = input.nextLine();
                    System.out.print("Masukkan hari praktik: ");
                    String hari = input.nextLine();
                    System.out.print("Masukkan jam mulai: ");
                    String jamMulai = input.nextLine();
                    System.out.print("Masukkan jam selesai: ");
                    String jamSelesai = input.nextLine();
                    klinik.tambahDokter(nama, spesialis, hari, jamMulai, jamSelesai);
                }

                case 2 -> {
                    System.out.print("Masukkan nama dokter yang ingin dihapus: ");
                    String nama = input.nextLine();
                    klinik.hapusDokter(nama);
                }

                case 3 -> {
                    System.out.print("Masukkan nama dokter yang ingin diubah jadwalnya: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan hari baru: ");
                    String hariBaru = input.nextLine();
                    System.out.print("Masukkan jam mulai baru: ");
                    String jm = input.nextLine();
                    System.out.print("Masukkan jam selesai baru: ");
                    String js = input.nextLine();
                    klinik.editJadwal(nama, hariBaru, jm, js);
                }

                case 4 -> klinik.tampilkanSemuaDokter();

                case 5 -> {
                    System.out.print("Masukkan hari praktik yang ingin dicari: ");
                    String hari = input.nextLine();
                    klinik.cariDokterBerdasarkanHari(hari);
                }

                case 6 -> System.out.println("Keluar dari program...");

                default -> System.out.println("Pilihan tidak valid, coba lagi!\n");
            }

        } while (pilihan != 6);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.jalankanMenu();
    }
}
