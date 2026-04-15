import java.util.Date;

class Message {
    private String sender;
    private String content;
    private String time;

    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.time = new Date().toString();
    }

    public String getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public String getTime() {
        return time;
    }
}