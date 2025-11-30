package tp.interfacee.notification;

public class PushNotification implements Notification{
	private String appId;

	/**
	 * @param appId
	 */
	public PushNotification(String appId) {
		super();
		this.appId = appId;
	}

	@Override
	public void send(String recipient, String message) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getPriority() {
		// TODO Auto-generated method stub
		return 3;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "Push";
	}
	
	
}
