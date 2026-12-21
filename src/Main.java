import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import models.Contact;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Contact> contacts = new ArrayList<>();

    private final Path file = Path.of("contacts.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private boolean running = true;


    void main() {

        loadContacts();

        while (running) {
            showMenu();

            int choice = readInt("");

            handleOption(choice);
        }

        IO.println("\nKontaktboken stängd.");
    }


    private void handleOption(int choice) {
        switch (choice) {
            case 1 -> addContact();
            case 2 -> showContacts();
            case 3 -> showContact();
            case 4 -> editContact();
            case 5 -> removeContact();
            case 6 -> running = false;
            default -> IO.println("Okänt menyval, välj 1-6.");
        }
    }


    void showMenu() {
        IO.println("\n--KONTAKTBOK--");
        IO.println("1. Skapa kontakt");
        IO.println("2. Visa alla kontakter");
        IO.println("3. Visa enskild kontakt");
        IO.println("4. Redigera kontakt");
        IO.println("5. Ta bort kontakt");
        IO.println("6. Avsluta");
        IO.print("Menyval: ");
    }

    int readInt(String question) {
        while (true) {
            String input = readText(question);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Endast heltal tillåtna.");
            }
        }
    }


    void addContact() {
        String name = readName();
        String email = readEmail();
        String phone = readPhone();
        contacts.add(new Contact(name, email, phone));
        saveContacts();
    }

    String readText(String question) {
        IO.print(question);
        return scanner.nextLine().trim();
    }

    String readName() {
        while (true) {
            String name = readText("Namn: ");
            String error = Contact.validateName(name);
            if (error == null) {
                return name;
            }
            IO.println(error);
        }
    }

    String readEmail() {
        while (true) {
            String email = readText("Email: ");
            String error = Contact.validateEmail(email);
            if (error != null) {
                IO.println(error);
            } else if (findContactByEmail(email) != null) {
                IO.println("Kontakt med epostadressen finns redan.");
            } else {
                return email;
            }
        }
    }

    String readPhone() {
        while (true) {
            String phone = readText("Telefonnummer: ");
            String error = Contact.validatePhone(phone);
            if (error == null) {
                return phone;
            }
            IO.println(error);
        }
    }

    Contact findContactByEmail(String email) {
        for (Contact contact : contacts) {
            if (contact.getEmail().equalsIgnoreCase(email)) {
                return contact;
            }
        }
        return null;
    }


    void showContacts() {
        if (contacts.isEmpty()) {
            IO.println("Listan är tom.");
            return;
        }
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            IO.println((i + 1) + ". " + contact.getName() + ", " + contact.getEmail() + ", " + contact.getPhone());
        }
    }


    void showContact() {
        int index = findContact();
        if (index != -1) {
            IO.println(contacts.get(index));
        }
    }

    int findContact() {
        if (contacts.isEmpty()) {
            IO.println("Listan är tom.");
            return -1;
        }
        IO.print("Vilket nummer? ");
        int number = readInt("");
        int index = number - 1;
        if (index < 0 || index >= contacts.size()) {
            IO.println("Det finns ingen kontakt på post nummer: " + number + "\n");
            return -1;
        }
        return index;
    }


    void editContact() {
        int index = findContact();
        if (index == -1) {
            IO.println("Kontakten hittades inte.");
            return;
        }
        Contact contact = contacts.get(index);

        IO.println("Vad vill du ändra?");
        IO.println("1. Namn");
        IO.println("2. E-post");
        IO.println("3. Telefon");
        String choice = readText("Val: ");

        switch (choice) {
            case "1" -> contact.setName(readName());
            case "2" -> contact.setEmail(readEmail());
            case "3" -> contact.setPhone(readPhone());
            default -> {
                IO.println("Ogiltigt val.");
                return;
            }
        }

        saveContacts();

        IO.println("Uppdaterad kontakt: " + contact);
    }


    void removeContact() {
        int index = findContact();
        if (index != -1) {
            Contact removed = contacts.remove(index);
            saveContacts();
            IO.println("Raderad kontakt: " + removed);
        }

    }


    void loadContacts() {
        if (!Files.exists(file)) {
            return;
        }
        try {
            String text = Files.readString(file);
            Contact[] array = gson.fromJson(text, Contact[].class);
            if (array == null) {
                return;
            }

            int skipped = addValidContacts(array);
            IO.println("Läste in " + contacts.size() + " användare.");
            if (skipped > 0) {
                IO.println("Hoppade över " + skipped + " användare med ogiltiga värden.");
            }
        } catch (IOException e) {
            IO.println("Kunde inte läsa: " + e.getMessage());
        } catch (JsonSyntaxException e) {
            IO.println("Trasig fil");
        }
    }

    private int addValidContacts(Contact[] array) {
        int skipped = 0;

        for (Contact contact : array) {
            if (contact.validate() == null) {
                contacts.add(contact);
            } else {
                skipped++;
            }
        }
        return skipped;
    }


    void saveContacts() {
        try {
            Files.writeString(file, gson.toJson(contacts));
            IO.println("Sparade: " + contacts.size() + " användare.");
        } catch (IOException e) {
            IO.println("Kunde inte spara.");
        }
    }

}
