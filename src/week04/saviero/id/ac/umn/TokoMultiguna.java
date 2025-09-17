package week04.saviero.id.ac.umn;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TokoMultiguna {
    private static List<Barang> daftarBarang = new ArrayList<>();
    private static List<Order> daftarOrder = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static int nextOrderId = 1;

    public static void main(String[] args) {
        initData();
        menuUtama();
    }

    private static void initData() {
        daftarBarang.add(new Barang(1, "Pulpen Easy Gel 0.5mm", 120, 2000));
        daftarBarang.add(new Barang(2, "Penggaris 30cm", 30, 5000));
        daftarBarang.add(new Barang(3, "Tipe-x Roller", 30, 7000));
        daftarBarang.add(new Barang(4, "Pensil Mekanik", 50, 5000));
        daftarBarang.add(new Barang(5, "Buku Tulis", 100, 6000));
    }

    private static void menuUtama() {
        while (true) {
            System.out.println();
            System.out.println("|------------Menu Toko Multiguna-----------|");
            System.out.println("1. Pesan Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilihan : ");
            String pilihan = sc.nextLine().trim();

            switch (pilihan) {
                case "1":
                    pesanBarang();
                    break;
                case "2":
                    lihatPesanan();
                    break;
                case "0":
                    System.out.println("Terima kasih. Program selesai.");
                    return;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void tampilkanDaftarBarang() {
        System.out.println();
        System.out.println("Daftar Barang Toko Multiguna");
        System.out.println("---------------------------------------");
        for (Barang b : daftarBarang) {
            b.printInfo();
        }
        System.out.println("Ketik 0 untuk batal");
    }

    private static Barang cariBarangById(int id) {
        for (Barang b : daftarBarang) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private static void pesanBarang() {
        tampilkanDaftarBarang();
        System.out.print("Pesan Barang (ID) : ");
        String sId = sc.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(sId);
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid. Kembali ke menu utama.");
            return;
        }

        if (id == 0) {
            System.out.println("Batal. Kembali ke menu utama.");
            return;
        }

        Barang barangTerpilih = cariBarangById(id);
        if (barangTerpilih == null) {
            System.out.println("ID Barang Tidak Sesuai Pilihan");
            return;
        }

        System.out.print("Masukkan Jumlah : ");
        String sQty = sc.nextLine().trim();
        int qty;
        try {
            qty = Integer.parseInt(sQty);
        } catch (NumberFormatException e) {
            System.out.println("Jumlah tidak valid. Kembali ke menu utama.");
            return;
        }

        if (qty <= 0) {
            System.out.println("Jumlah harus di atas nol. Kembali ke menu utama.");
            return;
        }

        if (qty > barangTerpilih.getStock()) {
            System.out.println("Jumlah Barang Tidak Sesuai Stock");
            return;
        }

        int totalHarga = barangTerpilih.getHarga() * qty;
        System.out.println(qty + " @ " + barangTerpilih.getNama() + " dengan total harga " + totalHarga);

        System.out.print("Masukkan jumlah uang : ");
        String sUang = sc.nextLine().trim();
        int uang;
        try {
            uang = Integer.parseInt(sUang);
        } catch (NumberFormatException e) {
            System.out.println("Input uang tidak valid. Kembali ke menu utama.");
            return;
        }

        if (uang < totalHarga) {
            System.out.println("Jumlah uang tidak mencukupi");
            return;
        }

        barangTerpilih.minusStock(qty);
        Order order = new Order(nextOrderId++, barangTerpilih, qty);
        daftarOrder.add(order);
        int kembalian = uang - totalHarga;
        System.out.println("Berhasil dipesan");
        if (kembalian > 0) {
            System.out.println("Kembalian : " + kembalian);
        }
    }

    private static void lihatPesanan() {
        System.out.println();
        if (daftarOrder.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.println("Daftar Pesanan Toko Multiguna");
        for (Order o : daftarOrder) {
            o.printOrder();
        }
        System.out.println("Total semua pesanan (pendapatan): " + Order.totalAllOrders);
        System.out.println("---------------------------------------");
    }
}
