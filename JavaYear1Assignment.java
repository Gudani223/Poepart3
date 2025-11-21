import java.util.Scanner;

public class JavaYear1Assignment {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Registration r = new Registration();

        System.out.println("=== REGISTRATION ===");
        System.out.print("Enter username: ");
        String u = scan.nextLine();
        System.out.print("Enter password: ");
        String p = scan.nextLine();

        if (!r.registerUser(u, p)) return;

        Login l = new Login(r.getUsername(), r.getPassword());

        System.out.println("=== LOGIN ===");
        System.out.print("Enter username: ");
        String lu = scan.nextLine();
        System.out.print("Enter password: ");
        String lp = scan.nextLine();

        if (!l.loginUser(lu, lp)) return;

        ChatManager cm = new ChatManager();

        System.out.println("=== MESSAGE SYSTEM ===");
        System.out.print("Enter recipient: ");
        String rec = scan.nextLine();
        System.out.print("Enter message: ");
        String msg = scan.nextLine();

        cm.processMessage(rec, msg);

        System.out.println("\n=== REPORT ===");
        MessageService ms = cm.getService();
        ms.displayReport();
    }
}
