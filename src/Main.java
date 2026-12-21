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

    //behåller main kort och anropar metod som läser in sparade kontakter
    //anropar menyn för input från användaren
    void main() {

        loadContacts();

        while (running) {
            showMenu();

            int choice = readInt("");

            handleOption(choice);
        }

        IO.println("\nKontaktboken stängd.");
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

    //anropar metoden kopplade till menyvalen
    //default visas om 1-6 inte väljs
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

    //garanterar att endast heltal används där de ska, inte bokstäver eller decimaltal tex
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

    //skriver ut frågan, läser raden, tar bort mellanslag
    //förenklar textinläsning, anropas i andra metoder
    String readText(String question) {
        IO.print(question);
        return scanner.nextLine().trim();
    }

    //lägger till namn, mejl, telefonnummer och sparar kontakten
    void addContact() {
        String name = readName();
        String email = readEmail();
        String phone = readPhone();
        contacts.add(new Contact(name, email, phone));
        saveContacts();
    }

    //läser in namn och returnerar till name ifall validerat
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

    //läser in mejl och returnerar till email ifall validerat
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

    //anropas ovan i readEmail, så att användaren inte kan spara samma mejladress mer än en gång
    Contact findContactByEmail(String email) {
        for (Contact contact : contacts) {
            if (contact.getEmail().equalsIgnoreCase(email)) {
                return contact;
            }
        }
        return null;
    }

    //läser in nummer och returnerar till phone ifall validerat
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


    //visar alla kontakter i listan
    //returnerar felmeddelande om tom
    //for-loop skriver ut kontakter i listan i nummerordning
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

    //anropas i ovan metod, samt editContact och removeContact
    //returnerar felmeddelande ifall listan är tom
    //returnerar felmeddelande ifall fel index angetts (finns inte i listan)
    //returnerar index till showContact så kontakt på valt index kan visas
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

    //redigerar enskild kontakt, switch med meny för namn/e-post/nummer
    //returnerar felmeddelande ifall fel index angetts
    //sparar redigeringen och skriver ut uppdateringen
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

    //tar bort vald kontakt baserad på index i listan
    //sparar raderingen och skriver ut bekräftelse av raderad kontakt
    void removeContact() {
        int index = findContact();
        if (index != -1) {
            Contact removed = contacts.remove(index);
            saveContacts();
            IO.println("Raderad kontakt: " + removed);
        }
    }

    //laddar sparade kontakter från tidigare användning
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

    //lägger in giltiga kontakter och räknar dem som hoppas över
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

    //sparar kontakter till nästa gång programmet körs
    void saveContacts() {
        try {
            Files.writeString(file, gson.toJson(contacts));
            IO.println("Sparade: " + contacts.size() + " användare.");
        } catch (IOException e) {
            IO.println("Kunde inte spara.");
        }
    }

}
