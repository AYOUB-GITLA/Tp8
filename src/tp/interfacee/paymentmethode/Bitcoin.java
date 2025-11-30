package tp.interfacee.paymentmethode;

public class Bitcoin implements PaymentMethode{
	private String walletAddress;
    private double balance;
    
	/**
	 * @param walletAddress
	 * @param balance
	 */
	public Bitcoin(String walletAddress, double balance) {
		super();
		this.walletAddress = walletAddress;
		this.balance = balance;
	}
	@Override
	public boolean pay(double amount) {
		 if (amount <= balance*91400) {
	            balance -= amount/91400;
	            System.out.printf("Bitcoin (%s) : payé %.4f dollars, reste %.4f BTC %n",
	                              walletAddress, amount, balance);
	            return true;
	        }
	        System.out.printf("Bitcoin (%s) : fond insuffisant (%.4f)<%.4f>%n",
	                          walletAddress, amount, balance);
	        return false;
	}
	@Override
	public boolean refund(double amount) {
		 balance += amount/91400;
	        System.out.printf("Bitcoin (%s) : remboursé %.4f dollars, solde %.4f BTC %n",
	                          walletAddress, amount, balance);
	        return true;
	}
	@Override
	public String getName() {
        return "Bitcoin[" + walletAddress + "]";
	}
    

    
}
