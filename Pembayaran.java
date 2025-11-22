public abstract class Pembayaran {
    private double jumlah;
    private String idTransaksi;

    // Constructor untuk mengisi data
    public Pembayaran(double jumlah, String idTransaksi) {
        this.jumlah = jumlah;
        this.idTransaksi = idTransaksi;
    }

    // Ini adalah method biasa (concrete method)
    public void tampilkanInfo() {
        System.out.println("--- Detail Transaksi ---");
        System.out.println("ID Transaksi: " + this.idTransaksi);
        System.out.println("Jumlah Bayar: Rp" + this.jumlah);
    }
    
    // Ini adalah ABSTRACT METHOD, hanya deklarasi, tanpa isi.
    public abstract void prosesPembayaran();
}