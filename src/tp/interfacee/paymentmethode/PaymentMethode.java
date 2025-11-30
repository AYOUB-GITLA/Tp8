package tp.interfacee.paymentmethode;

public interface PaymentMethode {
	boolean pay(double amount);
    boolean refund(double amount);
    String getName();
    

}
