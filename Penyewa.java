public class Penyewa {
    private String nama;
    private Kendaraan kendaraanDisewa;

    public Penyewa(String nama, Kendaraan kendaraanDisewa) {
        this.nama = nama;
        this.kendaraanDisewa = kendaraanDisewa;
    }

    public void tampilkanInfoPenyewa() {
        System.out.println("Nama Penyewa: " + nama);
        System.out.println("Kendaraan yang Disewa:");
        kendaraanDisewa.tampilkanInfo();
        System.out.println("----------------------");
    }

    public String getNama() {
        return nama;
    }

    public Kendaraan getKendaraanDisewa() {
        return kendaraanDisewa;
    }
}
