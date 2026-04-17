package iuh.fit;

public class Momo implements PaymentStrategy {
    @Override
    public  void pay(double amount) {
        System.out.println("Thanh toán thành công bằng momo với số tiền: "+amount);
    }

    public Momo() {
    }
}
