import java.util.ArrayList;

public class MessageService {

    private static ArrayList<Message> sentMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();

    private static ArrayList<Long> messageIDs = new ArrayList<>();
    private static ArrayList<String> messageHashes = new ArrayList<>();

    public void sendMessage(Message m) {
        sentMessages.add(m);
        messageIDs.add(m.getMessageID());
        messageHashes.add(m.getMessageHash());
    }

    public void storeMessage(Message m) {
        storedMessages.add(m);
    }

    public void disregardMessage(Message m) {
        disregardedMessages.add(m);
    }

    public void displaySenderRecipient() {
        for (Message m : sentMessages) {
            System.out.println("Sender ID: " + m.getMessageID() + 
                               " | Recipient: " + m.getRecipient());
        }
    }

    public String displayLongest() {
        Message longest = null;

        for (Message m : sentMessages) {
            if (longest == null || m.getText().length() > longest.getText().length()) {
                longest = m;
            }
        }

        return longest != null ? longest.getText() : "No messages.";
    }

    public String searchByID(Long id) {
        for (Message m : sentMessages) {
            if (m.getMessageID() == id) return m.getText();
        }
        return "Message not found.";
    }

    public static void searchByRecipient(String r) {
        for (Message m : sentMessages) {
            if (m.getRecipient().equals(r)) {
                System.out.println(m.getText());
            }
        }
    }

    public void displayReport() {
        for (Message m : sentMessages) {
            System.out.println("---- MESSAGE ----");
            System.out.println("Hash: " + m.getMessageHash());
            System.out.println("Recipient: " + m.getRecipient());
            System.out.println("Text: " + m.getText());
        }
    }
}
