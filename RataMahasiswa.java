import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RataMahasiswa {
    // Inner class cukup static supaya tetap di 1 file
    static class Mahasiswa {
        String nama;
        double nilai;
        Mahasiswa(String nama, double nilai) {
            this.nama = nama;
            this.nilai = nilai;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Mahasiswa> daftar = new ArrayList<>();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah;
        try {
            jumlah = Integer.parseInt(input.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Input jumlah salah. Program selesai.");
            input.close();
            return;
        }

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Masukkan nama dan nilai (format: nama,nilai): ");
            String line = input.nextLine();
            String[] parts = line.split(",");
            if (parts.length < 2) {
                System.out.println("Format salah. Ulangi input ke-" + i);
                i--;
                continue;
            }
            String nama = parts[0].trim();
            double nilai;
            try {
                nilai = Double.parseDouble(parts[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Nilai harus angka. Ulangi input ke-" + i);
                i--;
                continue;
            }
            daftar.add(new Mahasiswa(nama, nilai));
        }

        double total = 0;
        for (Mahasiswa m : daftar) total += m.nilai;
        double rata = (jumlah > 0) ? total / jumlah : 0;

        System.out.printf("%nRata-rata: %.2f%n", rata);
        System.out.println("Mahasiswa di atas rata-rata:");
        boolean ada = false;
        for (Mahasiswa m : daftar) {
            if (m.nilai > rata) {
                System.out.println("- " + m.nama);
                ada = true;
            }
        }
        if (!ada) System.out.println("Tidak ada mahasiswa di atas rata-rata.");
        input.close();
    }
}
