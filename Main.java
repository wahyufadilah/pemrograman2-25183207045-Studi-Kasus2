
public class Main {
    public static void main(String[] args) {
        Pembayaran p1 = new Tunai();
        Pembayaran p2 = new EWallet();
        
        p1.bayar(15000);
        p2.bayar(20000);
    }
}
