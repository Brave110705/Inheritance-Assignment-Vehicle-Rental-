public class MainRental {
    public static void main(String[] args) {
        SistemRental sistem = new SistemRental();


        Mobil mobil1 = new Mobil("Toyota", "Avanza", 2020, 4);
        Motor motor1 = new Motor("Honda", "Vario", 2022, 2);
        Sepeda sepeda1 = new Sepeda("Polygon", "Strattos", 2021, "Balap");

        sistem.tambahKendaraan(mobil1);
        sistem.tambahKendaraan(motor1);
        sistem.tambahKendaraan(sepeda1);

        sistem.tampilkanDaftarKendaraan();

        Penyewa penyewa1 = new Penyewa("Budi", mobil1);
        Penyewa penyewa2 = new Penyewa("Ani", sepeda1);

        sistem.tambahPenyewa(penyewa1);
        sistem.tambahPenyewa(penyewa2);

        System.out.println();
        sistem.tampilkanDaftarPenyewa();
    }
}
