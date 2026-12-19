public class EWallet implements Pembayaran {

    @Override
    public void bayar(int jumlah) {
        System.out.println("Pembayaran e-wallet sebesar Rp" + jumlah + " berhasil.");
    }
}
