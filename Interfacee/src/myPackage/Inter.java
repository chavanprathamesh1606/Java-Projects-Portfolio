package myPackage;

interface MessageSender{
	void send(String Message)
}

class EmailSender implements MessageSender{
	public void send(String message) {
		System.out.println();
	}
}

class smsSender implements MessageSender{
	public void send(String message) {
		System.out.println();
	}
}
public class NotificationServices {
	private final MessageSender sender;
	
	Notificationervices()

}
