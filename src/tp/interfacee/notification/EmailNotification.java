package tp.interfacee.notification;

public class EmailNotification implements Notification{
    private String fromAddress;

	/**
	 * @param fromAddress
	 */
	public EmailNotification(String fromAddress) {
		super();
		this.fromAddress = fromAddress;
	}

	@Override
	public void send(String recipient, String message) {
		// TODO Auto-generated method stub
		System.out.printf("[Email] From: %s To: %s — %s%n",
	            fromAddress, recipient, message);
	}

	@Override
	public int getPriority() {
		// TODO Auto-generated method stub
		 return 1; }

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "Email"; 
	}


}
