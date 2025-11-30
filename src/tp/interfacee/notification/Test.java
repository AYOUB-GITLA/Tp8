package tp.interfacee.notification;

public class Test {

	public static void main(String[] args) {
		NotificationManager mgr = new NotificationManager();

        mgr.addChannel(new EmailNotification("no-reply@monapp.com"));
        mgr.addChannel(new SmsNotification("+33123456789"));
        mgr.addChannel(new PushNotification("com.monapp.id"));

        mgr.broadcast("user@example.com", "Votre commande est expédiée.");
        mgr.broadcast("+33987654321", "Votre code de vérification est 123456.");
	}

}
