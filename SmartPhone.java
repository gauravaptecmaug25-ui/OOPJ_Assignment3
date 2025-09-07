interface Callable{
	void makeCall(String number);
}

interface Messaging{
	void sendMessage(String number, String message);
}

interface Internet{
	void browse(String website);
}

class SmartPhone implements Callable, Messaging, Internet{
	String number;
	String message;
	String website;
	
	@Override
	public void makeCall(String number){
		System.out.println("Calling " + number);
	}
	
	@Override
	public void sendMessage(String number, String message){
		System.out.println("Sending message to " + number + ":" + message);
	}
	
	@Override
	public void browse(String website){
		System.out.println("Browsing Website: " + website);
	}
	
	public static void main(String[] args){
		SmartPhone s1 = new SmartPhone();
		s1.makeCall("9876543210");
		s1.sendMessage("9876543210", "Hello");
		s1.browse("www.google.com");
	}
}