package tp.interfacee.notification;

public class SmsNotification implements Notification {
	private String senderNumber;

	/**
	 * @param senderNumber
	 */
	public SmsNotification(String senderNumber) {
		super();
		this.senderNumber = senderNumber;
	}

	@Override
	public void send(String recipient, String message) {
		// TODO Auto-generated method stub
		 System.out.printf("[SMS] From: %s To: %s — %s%n",
		            senderNumber, recipient, message);
	}

	@Override
	public int getPriority() {
		// TODO Auto-generated method stub
		return 2;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "SMS";
	}

}
