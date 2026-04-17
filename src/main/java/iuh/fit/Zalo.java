package iuh.fit;

public class Zalo  implements PaymentStrategy{
    @Override
    public  void pay(double amount) {
        System.out.println("Thanh toán thành công bằng zalo pay với số tiền: "+amount);
    }
}
