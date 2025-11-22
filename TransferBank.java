public class TransferBank extends Pembayaran {
    // Atribut privat
    private String namaBank;
    private String nomorRekening;

    // Constructor untuk TransferBank
    public TransferBank(double jumlah, String idTransaksi, String namaBank, String nomorRekening) {
        // Panggil constructor superclass (Pembayaran)
        super(jumlah, idTransaksi);
        this.namaBank = namaBank;
        this.nomorRekening = nomorRekening;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Memproses pembayaran via Transfer Bank ke " + this.namaBank + " (No. Rek: " + this.nomorRekening + ")");
        System.out.println("Silakan selesaikan transfer Anda.");
    }
}