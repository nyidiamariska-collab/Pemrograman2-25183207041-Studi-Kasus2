public class Tunai implements Pembayaran {

    @Override
    public void bayar(int jumlah) {
        System.out.println("Pembayaran tunai sebesar Rp" + jumlah + " berhasil.");
    }
}
