package week04.saviero.id.ac.umn;

public class Order {
    private int id;
    private int jumlah;
    private Barang barang;
    public static int totalAllOrders = 0;

    public Order(int id, Barang barang, int jumlah) {
        this.id = id;
        this.barang = barang;
        this.jumlah = jumlah;
        totalAllOrders += (barang.getHarga() * jumlah);
    }

    public int getId() { return id; }
    public int getJumlah() { return jumlah; }
    public Barang getBarang() { return barang; }
    public int getTotal() { return barang.getHarga() * jumlah; }

    public void printOrder() {
        System.out.println("ID      : " + id);
        System.out.println("Nama    : " + barang.getNama());
        System.out.println("Jumlah  : " + jumlah);
        System.out.println("Total   : " + getTotal());
        System.out.println("---------------------------------------");
    }
}
