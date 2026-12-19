public class MainClass {
    public static void main(String[] args) {
        Pembayaran pembayaranTunai = new Tunai();
        Pembayaran pembayaranEWallet = new EWallet();

        pembayaranTunai.bayar(15000);
        pembayaranEWallet.bayar(20000);
    }
}
