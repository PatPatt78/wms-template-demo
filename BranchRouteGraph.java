import java.util.Scanner;

/**
 * Modul 7: Graph (MST & BFS/DFS)
 * Menghitung rute distribusi antar-gudang cabang dengan total jarak terpendek
 * menggunakan Minimum Spanning Tree (Prim / Kruskal) serta memeriksa keterhubungan jalur (BFS / DFS).
 *
 * PANDUAN ANGGOTA 7:
 * - Representasikan graf berbobot tak berarah (Adjacency Matrix atau Adjacency List).
 * - Operasi wajib:
 *   1. Tambah/tampilkan cabang gudang (vertex) dan jalur distribusi beserta jarak km (edge).
 *   2. Hitung Minimum Spanning Tree (Prim atau Kruskal) dan total jarak minimumnya.
 *   3. Cek keterhubungan antar cabang / traversal rute menggunakan BFS atau DFS.
 * - JANGAN ubah nama class `BranchRouteGraph` dan signature `public static void run(Scanner scanner)`.
 */
public class BranchRouteGraph {

    // TODO: Definisikan struktur Graph (vertex cabang, edge berbobot jarak), MST (Prim/Kruskal), dan BFS/DFS

    /**
     * Entry method yang dipanggil oleh Main.java.
     * JANGAN ubah nama class dan signature method ini.
     */
    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("  MODUL 7: RUTE ANTAR-CABANG (GRAPH: MST & BFS/DFS)");
            System.out.println("----------------------------------------------------------");
            System.out.println("1. Tampilkan Peta Cabang & Jalur Distribusi");
            System.out.println("2. Tambah Jalur Antar-Cabang (Edge + Jarak)");
            System.out.println("3. Hitung Rute Optimal (MST: Prim / Kruskal)");
            System.out.println("4. Cek Keterhubungan Jalur Cabang (BFS / DFS)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih aksi (0-4): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Tampilkan semua gudang cabang dan jalur beserta jaraknya
                    System.out.println("[TODO] Fitur tampilkan graf cabang belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Tambahkan cabang/edge baru beserta bobot jarak
                    System.out.println("[TODO] Fitur tambah jalur cabang belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Jalankan algoritma MST (Prim atau Kruskal) dan cetak total jarak minimum
                    System.out.println("[TODO] Fitur MST (Prim/Kruskal) belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Jalankan BFS/DFS dari cabang asal untuk cek keterhubungan ke cabang tujuan
                    System.out.println("[TODO] Fitur BFS/DFS keterhubungan belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    /** Disediakan agar modul ini dapat diuji mandiri dengan `java BranchRouteGraph`. */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
