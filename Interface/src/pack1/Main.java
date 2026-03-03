package pack1;


interface Notification {
	void send();
}
class EmailNotification implements Notification {
	String Email;
	String Message;
	public EmailNotification(String email, String message) {
		super();
		Email = email;
		Message = message;
	}
	@Override
	public void send() {
		System.out.println("Email :" + Email);
		System.out.println("Message :"+ Message);
	}	
}
class SMSNotification implements Notification {
	long Mobile;
	String Text;
	public SMSNotification(long mobile, String text) {
		super();
		Mobile = mobile;
		Text = text;
	}
	@Override
	public void send () {
		System.out.println("Mobile :" + Mobile);
		System.out.println("Text :"+Text);
	}	
}
public class Main {

	public static void main(String[] args) {
		EmailNotification email=new EmailNotification("sairam@gmail.com",     "your order is shipped");
		SMSNotification sms=new SMSNotification(9876543210L,        "your order is delivered");
		email.send();
		System.out.println("====================================================");
		sms.send();
	}

}
