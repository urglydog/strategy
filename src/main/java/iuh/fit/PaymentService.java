package iuh.fit;

public class PaymentService {
    private PaymentStrategy strategy;
    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }
    public void executePayment(double amout){
        if(strategy==null){
            System.out.println("Vui lòng chọn phương thức thanh toán");
            return;
        }
        strategy.pay(amout);
    }
}
