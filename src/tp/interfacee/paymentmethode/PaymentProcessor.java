package tp.interfacee.paymentmethode;

public class PaymentProcessor {
	  private PaymentMethode[] methods;
	    private int count;
		/**
		 * 
		 */
		public PaymentProcessor() {
			methods = new PaymentMethode[3];
	        count   = 0;		}
	    
		public void addMethod(PaymentMethode m) {
	        if (count == methods.length) {
	            PaymentMethode[] tmp = new PaymentMethode[methods.length * 2];
	            System.arraycopy(methods, 0, tmp, 0, methods.length);
	            methods = tmp;
	        }
	        methods[count++] = m;
	    }

	    /**
	     * Pour chaque méthode : tente un paiement, puis un remboursement partiel.
	     */
	    public void processPayments(double amount) {
	        System.out.printf("=== Traitement des paiements de %.2f ===%n", amount);
	        for (int i = 0; i < count; i++) {
	            PaymentMethode m = methods[i];
	            System.out.println("-> Via " + m.getName());
	            boolean paid = m.pay(amount);
	            if (paid) {
	                m.refund(amount / 2);
	            }
	            System.out.println();
	        }
	    }

}
