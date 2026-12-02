import java.util.Scanner;

/**
 * Modul 3: Hash Table
 * Menyimpan database stok barang berbasis SKU/Kode Barcode sebagai Key
 * untuk pencarian kuantitas & lokasi rak dalam waktu rata-rata O(1).
 *
 * PANDUAN ANGGOTA 3:
 * - Implementasikan Hash Table manual (array of buckets + Separate Chaining atau Open Addressing).
 * - Buat fungsi hash sendiri (mis. hash dari String SKU/Barcode modulo ukuran tabel).
 * - Operasi wajib: insert/update stok barang, search berdasarkan SKU (O(1)),
 *   delete SKU, dan tampilkan isi tabel hash.
 * - JANGAN ubah nama class `InventoryHashTable` dan signature `public static void run(Scanner scanner)`.
 */
public class InventoryHashTable {

    // TODO: Definisikan Entry/Bucket (sku, namaBarang, kuantitas, lokasiRak) dan array buckets

    /**
     * Entry method yang dipanggil oleh Main.java.
     * JANGAN ubah nama class dan signature method ini.
     */
    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("  MODUL 3: DATABASE STOK BARANG (HASH TABLE - O(1))");
            System.out.println("----------------------------------------------------------");
            System.out.println("1. Tambah / Update Stok Barang (Put)");
            System.out.println("2. Cari Barang via SKU / Barcode (Get)");
            System.out.println("3. Hapus Data SKU (Remove)");
            System.out.println("4. Tampilkan Seluruh Tabel Hash");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih aksi (0-4): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Input SKU, nama barang, jumlah stok, dan kode rak lalu masukkan ke Hash Table
                    System.out.println("[TODO] Fitur Put Hash Table belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Input SKU lalu cari kuantitas dan lokasi rak dalam O(1)
                    System.out.println("[TODO] Fitur Get/Search SKU belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Input SKU lalu hapus entry dari Hash Table
                    System.out.println("[TODO] Fitur Remove SKU belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Tampilkan semua bucket beserta item yang tersimpan
                    System.out.println("[TODO] Fitur tampilkan Hash Table belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    /** Disediakan agar modul ini dapat diuji mandiri dengan `java InventoryHashTable`. */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
