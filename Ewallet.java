public class Ewallet extends Pembayaran {
    // Atribut privat
    private String namaAkun;
    private double saldo;

    // Constructor untuk Ewallet
    public Ewallet(double jumlah, String idTransaksi, String namaAkun, double saldo) {
        // Panggil constructor superclass (Pembayaran)
        super(jumlah, idTransaksi);
        this.namaAkun = namaAkun;
        this.saldo = saldo;
    }

    /**
     * Wajib meng-implementasikan abstract method dari superclass.
     * Isinya berbeda dari implementasi di TransferBank.
     */
    @Override
    public void prosesPembayaran() {
        System.out.println("Memproses pembayaran via E-Wallet (Akun: " + this.namaAkun + ")");
        System.out.println("Pembayaran berhasil!");
    }
}