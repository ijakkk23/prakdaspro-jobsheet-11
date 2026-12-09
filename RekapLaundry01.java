import java.util.Scanner;

public class RekapLaundry01 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian layanan " + layanan[i] + " (kg):");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
            System.out.println();
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("=== DATA REKAP LAUNDRY ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i] + "\t\t");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int max = 0;
        int idxMax = 0;

        for (int i = 0; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > max) {
                max = total;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + max + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int max = 0;
        int idxHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > max) {
                max = totalHari;
                idxHari = j;
            }
        }
        return idxHari;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN SELAMA 6 HARI ===");
        int totalSemua = 0;

        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            totalSemua += pendapatan;
            System.out.println(layanan[i] + " (" + berat + " kg): Rp" + pendapatan);
        }
        System.out.println("Total pendapatan keseluruhan: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[4][6];

        inputData(data, layanan, hari);
        tampilData(data, layanan, harga, hari);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        hitungPendapatan(data, layanan, harga);
        sc.close();
    }
}