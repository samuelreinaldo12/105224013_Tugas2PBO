import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM ANALISIS NILAI MAHASISWA ===");
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        // 1. Deklarasi Array
        int[] nilaiMahasiswa = new int[jumlah];

        // 2. Perulangan untuk Input Nilai
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
                System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                i--; // Mengulang input untuk indeks yang sama
            } else {
                nilaiMahasiswa[i] = tempNilai;
            }
        }
        
        System.out.println("=== HASIL ANALISIS ===");
        double total = 0;
        int tertinggi = nilaiMahasiswa[0];
        int terendah = nilaiMahasiswa[0];
        int jumlahLulus = 0;

        //Hitung Statistik & Tampilkan Status Kelulusan
        for (int i = 0; i < jumlah; i++) {
            int nilai = nilaiMahasiswa[i];
            total += nilai;

            //Cari nilai Tertinggi & Terendah
            if (nilai > tertinggi) tertinggi = nilai;
            if (nilai < terendah) terendah = nilai;

            //ngecek Kelulusan
            String status = (nilai >= 75) ? "Lulus" : "Tidak Lulus";
            if (nilai >= 75) jumlahLulus++;

            System.out.println("Mahasiswa " + (i + 1) + ": " + nilai + " (" + status + ")");
        }

        //Hitung Rata-ratanya
        double rataRata = total / jumlah;

        //Hitung mahasiswa di atas rata-rata
        int diAtasRataRata = 0;
        for (int nilai : nilaiMahasiswa) {
            if (nilai > rataRata) {
                diAtasRataRata++;
            }
        }

        // Tampilkan Ringkasan Akhir
        System.out.println("----------------------");
        System.out.printf("Nilai Rata-rata: %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi: " + tertinggi);
        System.out.println("Nilai Terendah : " + terendah);
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-rata: " + diAtasRataRata);
        System.out.println("=======================================");

        input.close();
    }
}