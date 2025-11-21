public class ChatManager {

    private MessageService service = new MessageService();

    public void processMessage(String recipient, String text) {

        Message m = new Message(recipient, text);

        if (text.length() < 5) {
            service.disregardMessage(m);
            System.out.println("Message disregarded.");
        } else if (text.length() <= 20) {
            service.storeMessage(m);
            System.out.println("Message stored.");
        } else {
            service.sendMessage(m);
//            System.out.println("Message sent.");
        }
    }

    public MessageService getService() {
        return service;
    }
}
