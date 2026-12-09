public class PengunjungCafe01 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja " + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        System.out.println("\n=== Total Belanja ===");
        System.out.println("Total 1 item : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item : Rp" + hitungTotalBelanja(10000, 15000, 20000, 18000, 22000));
    }
}
