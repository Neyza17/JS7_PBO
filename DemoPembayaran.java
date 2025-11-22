public class DemoPembayaran {
    public static void main(String[] args) {
        
        System.out.println("=== Tes Pembayaran via Bank ===");
        // 1. Buat instansiasi objek dari subclass TransferBank
        Pembayaran bayarBank = new TransferBank(150000, "TRF-001", "Bank BCA", "1234567890");
        
        // 2. Eksekusi method-method yang dimiliki
        bayarBank.tampilkanInfo();    // Memanggil method dari superclass
        bayarBank.prosesPembayaran(); // Memanggil method override dari subclass

        System.out.println("\n=================================");
        System.out.println("\n=== Tes Pembayaran via E-Wallet ===");
        
        // 1. Buat instansiasi objek dari subclass Ewallet
        Pembayaran bayarEwallet = new Ewallet(50000, "EWL-002", "Akun Ewallet (081...)", 1000000);
        
        // 2. Eksekusi method-method yang dimiliki
        bayarEwallet.tampilkanInfo();    // Memanggil method dari superclass
        bayarEwallet.prosesPembayaran(); // Memanggil method override dari subclass
    }
}