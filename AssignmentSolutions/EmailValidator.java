import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Email address: ");
        String email = input.nextLine();

        boolean valid = true;
        for (int i = 0; i < email.length(); i++) {
            if (Character.isWhitespace(email.charAt(i))) {
                valid = false;
            }
        }

        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        if (at <= 0 || at != lastAt || dot <= at + 1 || dot >= email.length() - 2) {
            valid = false;
        } else {
            String local = email.substring(0, at);
            String domain = email.substring(at + 1);
            if (local.startsWith(".") || local.endsWith(".")
                    || domain.startsWith(".") || domain.contains("..")) {
                valid = false;
            }
        }

        if (valid) {
            System.out.println("Valid email address");
        } else {
            System.out.println("Invalid email address");
        }
        input.close();
    }
}
