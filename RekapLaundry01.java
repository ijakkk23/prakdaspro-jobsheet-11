import java.util.Scanner;

public class RekapLaundry01 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, int jmlHari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian layanan " + layanan[i] + " (kg):");
            for (int j = 0; j < jmlHari; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("\n=== DATA REKAP LAUNDRY ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < jmlHari; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i] + "\t\t");
            for (int j = 0; j < jmlHari; j++) {
                System.out.print(data[i][j] + "\t\t");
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

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("\n=== PENDAPATAN SELAMA " + jmlHari + " HARI ===");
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
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            sc.nextLine();
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();
        }

        inputData(data, layanan, jmlHari);
        tampilData(data, layanan, harga, jmlHari);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        hitungPendapatan(data, layanan, harga, jmlHari);
        sc.close();
    }
}
