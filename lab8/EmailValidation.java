import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter student email address: ");
        String email = inp.nextLine();
        email = email.trim();
        System.out.println("\nTrimmed Email: " + email);
        System.out.println("Length of Email: " + email.length());
        int pos = email.indexOf('@');
        if (pos == -1) {
            System.out.println("Invalid email address!");
            inp.close();
            return;
        }
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);
        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("Belongs to BMSCE institution.");
        } else {
            System.out.println("Does not belong to BMSCE institution.");
        }
        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase Email: " + lowerEmail);
        System.out.print("Enter prefix: ");
        String prefix = inp.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("Email starts with the given prefix.");
        } else {
            System.out.println("Email does not start with the given prefix.");
        }
        if (lowerEmail.endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with bmsce.ac.in.");
        } else {
            System.out.println("Email does not end with bmsce.ac.in.");
        }
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updatedEmail);
        System.out.print("Enter character or sequence to search: ");
        String search = inp.nextLine();
        if (updatedEmail.contains(search.toLowerCase())) {
            System.out.println("Email contains the given sequence.");
        } else {
            System.out.println("Email does not contain the given sequence.");
        }
        System.out.print("\nEnter another email address: ");
        String email2 = inp.nextLine().trim();
        if (email.equalsIgnoreCase(email2)) {
            System.out.println("Both email addresses are identical.");
        } else {
            System.out.println("Email addresses are different.");
        }
        inp.close();
        System.out.println("\nBy Ankush Shenoy - 1WA25CS037");
    }
}