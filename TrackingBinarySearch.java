import java.util.Scanner;

/**
 * Modul 6: Binary Search
 * Melakukan pencarian nomor resi / ID paket pada manifest pengiriman yang telah terurut
 * dalam kompleksitas logaritmis O(log n).
 *
 * PANDUAN ANGGOTA 6:
 * - Implementasikan Binary Search secara manual (iteratif atau rekursif, jangan gunakan Arrays.binarySearch).
 * - Pastikan daftar nomor resi / ID paket dalam kondisi terurut sebelum dilakukan Binary Search.
 * - Operasi wajib: tampilkan daftar resi terurut, tambah/muat data resi, dan cari resi
 *   (tampilkan juga jumlah langkah/iterasi perbandingan sebagai bukti pencarian logaritmis).
 * - JANGAN ubah nama class `TrackingBinarySearch` dan signature `public static void run(Scanner scanner)`.
 */
public class TrackingBinarySearch {

    // TODO: Definisikan array/list paket terurut berdasarkan nomorResi dan method binarySearch()

    /**
     * Entry method yang dipanggil oleh Main.java.
     * JANGAN ubah nama class dan signature method ini.
     */
    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("  MODUL 6: PELACAKAN NOMOR RESI (BINARY SEARCH - O(log n))");
            System.out.println("----------------------------------------------------------");
            System.out.println("1. Tampilkan Daftar Resi Terurut");
            System.out.println("2. Cari Nomor Resi / ID Paket (Binary Search)");
            System.out.println("3. Tambah Data Resi Baru (Tetap Terurut)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih aksi (0-3): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Tampilkan semua nomor resi/ID paket yang sudah terurut
                    System.out.println("[TODO] Fitur tampilkan daftar resi belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Input nomor resi lalu jalankan Binary Search dan tampilkan status paket + jumlah langkah
                    System.out.println("[TODO] Fitur Binary Search resi belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Tambahkan data resi baru ke posisi yang menjaga urutan
                    System.out.println("[TODO] Fitur tambah resi belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    /** Disediakan agar modul ini dapat diuji mandiri dengan `java TrackingBinarySearch`. */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
