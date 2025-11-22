public class Lebah extends Hewan {
    public String kasta;

    public Lebah(String kasta, double berat, String makanan, String habitat) {
        super(berat, makanan, habitat);
        this.kasta = kasta;
    }

    @Override
    public void bergerak() {
       System.out.println("Mengepakkan sayap ke depan");
       System.out.println("Memutar sayap hampir 90 derajat");
       System.out.println("Mengepakkan sayap ke belakang");
    }

    @Override
    public void bernapas() {
        System.out.println("Otot perut mengendur, udara masuk melalui lubang di segmen tubuh");
        System.out.println("Trakea mengirim kan oksigen");
        System.out.println("Otor perut berkontraksi, udara dikeluarkan");
    }

    @Override
    public void cetakInfo() {
        System.out.println("Kasta   : " + this.kasta);
        super.cetakInfo();
    }
}