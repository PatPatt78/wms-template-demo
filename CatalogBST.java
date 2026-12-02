import java.util.Scanner;

/**
 * Modul 4: Binary Search Tree (BST)
 * Menata hirarki katalog barang berdasarkan rentang harga atau bobot paket
 * untuk pemrosesan in-order traversal (terurut naik secara otomatis).
 *
 * PANDUAN ANGGOTA 4:
 * - Implementasikan BST manual menggunakan Node (left, right) berbasis harga atau bobot.
 * - Operasi wajib: insert node barang, search berdasarkan harga/bobot atau filter rentang,
 *   delete node (opsional/nilai tambah), dan tampilkan katalog dengan In-Order Traversal.
 * - JANGAN ubah nama class `CatalogBST` dan signature `public static void run(Scanner scanner)`.
 */
public class CatalogBST {

    // TODO: Definisikan BSTNode (namaBarang, harga/bobot, left, right) dan root

    /**
     * Entry method yang dipanggil oleh Main.java.
     * JANGAN ubah nama class dan signature method ini.
     */
    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("  MODUL 4: HIRARKI KATALOG BARANG (BINARY SEARCH TREE)");
            System.out.println("----------------------------------------------------------");
            System.out.println("1. Tambah Barang ke Katalog (Insert BST)");
            System.out.println("2. Tampilkan Katalog Terurut (In-Order Traversal)");
            System.out.println("3. Cari Barang / Filter Rentang Harga atau Bobot");
            System.out.println("4. Hapus Barang dari Katalog (Delete BST)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih aksi (0-4): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Input data barang dan masukkan ke BST berdasarkan harga/bobot
                    System.out.println("[TODO] Fitur Insert BST belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Jalankan in-order traversal (left -> root -> right)
                    System.out.println("[TODO] Fitur In-Order Traversal belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Cari nilai spesifik atau barang dalam rentang [min, max]
                    System.out.println("[TODO] Fitur Search/Filter BST belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Hapus node dari BST (kasus 0, 1, dan 2 anak)
                    System.out.println("[TODO] Fitur Delete BST belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    /** Disediakan agar modul ini dapat diuji mandiri dengan `java CatalogBST`. */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
