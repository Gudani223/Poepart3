public class Message {

    private String recipient;
    private String text;
    private long messageID;
    private String messageHash;

    public Message(String recipient, String text) {
        this.recipient = recipient;
        this.text = text;
        this.messageID = System.currentTimeMillis();
        this.messageHash = Integer.toHexString(text.hashCode());
    }

    public String getRecipient() {
        return recipient;
    }

    public String getText() {
        return text;
    }

    public long getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }
}
