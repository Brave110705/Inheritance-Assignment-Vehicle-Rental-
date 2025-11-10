import java.util.ArrayList;

public class SistemRental {
    private ArrayList<Kendaraan> daftarKendaraan;
    private ArrayList<Penyewa> daftarPenyewa;

    public SistemRental() {
        daftarKendaraan = new ArrayList<>();
        daftarPenyewa = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("=== DAFTAR KENDARAAN TERSEDIA ===");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            System.out.println("[" + (i + 1) + "]");
            daftarKendaraan.get(i).tampilkanInfo();
            System.out.println();
        }
    }

    public void tambahPenyewa(Penyewa p) {
        daftarPenyewa.add(p);
    }

    public void tampilkanDaftarPenyewa() {
        System.out.println("=== DAFTAR PENYEWA ===");
        for (Penyewa p : daftarPenyewa) {
            p.tampilkanInfoPenyewa();
        }
    }
}
