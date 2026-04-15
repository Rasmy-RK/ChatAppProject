import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChatApp app = new ChatApp();

        while (true) {
            System.out.println("\n1.Register\n2.Send\n3.View Chat\n4.Show Users\n5.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter name: ");
                    app.registerUser(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Sender: ");
                    String s = sc.nextLine();
                    System.out.print("Receiver: ");
                    String r = sc.nextLine();
                    System.out.print("Message: ");
                    String m = sc.nextLine();
                    app.sendMessage(s, r, m);
                    break;

                case 3:
                    System.out.print("User1: ");
                    String u1 = sc.nextLine();
                    System.out.print("User2: ");
                    String u2 = sc.nextLine();
                    app.displayChat(u1, u2);
                    break;

                case 4:
                    app.showUsers();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}