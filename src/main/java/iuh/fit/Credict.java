package iuh.fit;

public class Credict  implements PaymentStrategy{
    @Override
    public  void pay(double amount) {
        System.out.println("Thanh toán thành công bằng thẻ với số tiền: "+amount);
    }
}
