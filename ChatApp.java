import java.util.*;

class ChatApp implements ChatService {

    private HashMap<String, ArrayList<Message>> chats = new HashMap<>();
    private HashMap<String, User> users = new HashMap<>();

    // Register user
    public void registerUser(String name) {
        String key = name.toLowerCase();
        users.putIfAbsent(key, new User(name));
        System.out.println(name + " registered.");
    }

    // Generate chat key
    private String getKey(String u1, String u2) {
        u1 = u1.toLowerCase();
        u2 = u2.toLowerCase();
        return (u1.compareTo(u2) < 0) ? u1 + "-" + u2 : u2 + "-" + u1;
    }

    @Override
    public void sendMessage(String sender, String receiver, String msg) {
        sender = sender.toLowerCase();
        receiver = receiver.toLowerCase();

        if (!users.containsKey(sender) || !users.containsKey(receiver)) {
            System.out.println("User not found!");
            return;
        }

        String key = getKey(sender, receiver);

        chats.putIfAbsent(key, new ArrayList<>());
        chats.get(key).add(new Message(sender, msg));

        System.out.println("Message sent ✔");
    }

    @Override
    public void displayChat(String u1, String u2) {
        String key = getKey(u1, u2);

        if (!chats.containsKey(key)) {
            System.out.println("No messages.");
            return;
        }

        System.out.println("\n--- Chat ---");
        for (Message m : chats.get(key)) {  // Iterable
            System.out.println(
                "[" + m.getTime() + "] " +
                m.getSender() + ": " + m.getContent()
            );
        }
    }

    
    public void showUsers() {
        System.out.println("Registered Users:");
        for (String u : users.keySet()) {
            System.out.println("- " + u);
        }
    }
}