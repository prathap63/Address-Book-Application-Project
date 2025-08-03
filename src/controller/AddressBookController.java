package controller;

import java.util.ArrayList;
import java.util.List;
import model.Contact;
import view.AddressBookView;

public class AddressBookController {
    private List<Contact> contactList = new ArrayList<>();
    private AddressBookView view;

    public AddressBookController(AddressBookView view) {
        this.view = view;
    }

    public void run() {
        while (true) {
            int choice = view.showMenu();
            switch (choice) {
                case 1:
                    Contact newContact = view.getContactDetails();
                    contactList.add(newContact);
                    view.showMessage("Contact added successfully.");
                    break;
                case 2:
                    view.displayContacts(contactList);
                    break;
                case 3:
                    view.displayContacts(contactList);
                    int index = view.getDeleteIndex();
                    if (index > 0 && index <= contactList.size()) {
                        contactList.remove(index - 1);
                        view.showMessage("Contact deleted.");
                    } else {
                        view.showMessage("Invalid contact number.");
                    }
                    break;
                case 4:
                    view.showMessage("Exiting Address Book. Goodbye!");
                    return;
                default:
                    view.showMessage("Invalid choice. Try again.");
            }
        }
    }
}
