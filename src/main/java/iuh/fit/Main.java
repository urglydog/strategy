package iuh.fit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.setStrategy(new Momo());
        service.executePayment(50000);

        service.setStrategy(new Credict());
        service.executePayment(50000);

        service.setStrategy(new Zalo());
        service.executePayment(50000);
    }
}