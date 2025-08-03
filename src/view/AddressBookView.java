package view;

import java.util.Scanner;
import model.Contact;
import java.util.List;

public class AddressBookView {
    private Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n--- Address Book Menu ---");
        System.out.println("1. Add Contact");
        System.out.println("2. View Contacts");
        System.out.println("3. Delete Contact");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        return scanner.nextInt();
    }

    public Contact getContactDetails() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        return new Contact(name, phone, email);
    }

    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        System.out.println("\n--- Contact List ---");
        int index = 1;
        for (Contact c : contacts) {
            System.out.println(index++ + ". " + c);
        }
    }

    public int getDeleteIndex() {
        System.out.print("Enter contact number to delete: ");
        return scanner.nextInt();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
