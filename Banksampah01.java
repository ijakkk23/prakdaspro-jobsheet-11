import java.util.Scanner;

public class Banksampah01 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Daftar Berat Setoran ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double hargaPerKg = 3000;
        System.out.println("\n--- Saldo Setiap Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: Rp%,.0f\n", (i + 1), saldo);
        }

        double total = totalSetoran(dataSetoran);
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);

        System.out.println("\n--- Ringkasan Bank Sampah ---");
        System.out.println("\nTotal berat setoran seluruh nasabah: " + total + " kg");
        System.out.println("Nasabah dengan setoran terbanyak  : Nasabah ke-" + (idxTerbanyak + 1) + " (" + dataSetoran[idxTerbanyak] + " kg)");
        sc.close();
    }
} 
