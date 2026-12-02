import java.util.Scanner;

/**
 * Modul 2: Stack (LIFO - Last-In, First-Out)
 * Mengatur tumpukan barang/kontainer vertikal di ruang simpan gudang utama.
 *
 * PANDUAN ANGGOTA 2:
 * - Implementasikan struktur data Stack secara manual (Array atau Linked List).
 * - Operasi wajib: push (taruh kontainer ke atas tumpukan), pop (ambil kontainer teratas),
 *   peek (lihat kontainer teratas), dan tampilkan isi tumpukan (dari atas ke bawah).
 * - JANGAN ubah nama class `WarehouseStack` dan signature `public static void run(Scanner scanner)`.
 */
public class WarehouseStack {

    // TODO: Definisikan Node/Class Kontainer (mis. kodeKontainer, namaBarang, beratKg) dan top stack

    /**
     * Entry method yang dipanggil oleh Main.java.
     * JANGAN ubah nama class dan signature method ini.
     */
    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("  MODUL 2: TUMPUKAN KONTAINER GUDANG (STACK - LIFO)");
            System.out.println("----------------------------------------------------------");
            System.out.println("1. Tambah Kontainer ke Tumpukan (Push)");
            System.out.println("2. Ambil Kontainer Teratas (Pop)");
            System.out.println("3. Lihat Kontainer Teratas (Peek)");
            System.out.println("4. Tampilkan Semua Tumpukan");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih aksi (0-4): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Minta input data kontainer lalu panggil method push()
                    System.out.println("[TODO] Fitur Push kontainer belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Panggil method pop() dan tampilkan kontainer yang diambil
                    System.out.println("[TODO] Fitur Pop kontainer belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Panggil method peek() dan tampilkan kontainer teratas
                    System.out.println("[TODO] Fitur Peek kontainer belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Tampilkan seluruh isi stack dari atas (top) ke bawah
                    System.out.println("[TODO] Fitur tampilkan stack belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    /** Disediakan agar modul ini dapat diuji mandiri dengan `java WarehouseStack`. */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
