import com.google.gson.JsonSyntaxException;
import models.Contact;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Contact> contacts = new ArrayList<>();

    Path file = Path.of("contacts.json");
    Gson gson = new GsonBuilder().setPrettyPrinting().create();

    void main () {

        loadContacts();
        boolean running = true;

          while(running){
              showMenu();

              int choice = readInt("");

              switch(choice) {
                  case 1 -> addContact();
                  case 2 -> showContacts();
                  case 3 -> findContact();
                  case 4 -> editContact();
                  case 5 -> removeContact();
                  case 6 -> running = false;
                  default ->IO.println("Okänt menyval, välj 1-6.");
              }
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

      // duplicerat?
//    String readText(String question) {
//        IO.print(question);
//        return scanner.nextLine();
//    }

    int readInt(String question) {
        while (true) {
            String input = readText(question);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Endast heltal tillåtna.");
            }
        }
//        IO.print(question);
//        int number = scanner.nextInt();
//        scanner.nextLine();
//        return number;
    }




    Contact readContact() {
        String name = readText("Namn: ");
        String email = readText("Emailadress: ");
        String phone = readText("Mobilnummer: ");
        return new Contact(name, email, phone);
    }




    void printContact(Contact contact) {
        IO.println("Ny kontakt: " + contact.getName() + ", mejladress: " + contact.getEmail() + ", telefonnummer: " + contact.getPhone());
    }






    void addContact() {
//        while (true) {
//            IO.print("Ny kontakt: (skriv klar för att avsluta) ");
//            String newContact = scanner.nextLine();
//            if (newContact.equalsIgnoreCase("Klar")) {
//                break;
//            }
//            contacts.add(readContact());
//        }
//        IO.println("Nya kontakter: " + contacts.size());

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
            if (error != null)  {
                IO.println(error);
            } else if (findContactByEmail(email) !=null) {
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
            IO.println(( i + 1) + ". " + contact.getName() + ", " + contact.getEmail() + ", " + contact.getPhone());
        }
    }

    Contact findContactByName(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                return contact;
            }
        }
        return null;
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
            IO.println("Det finns ingen post med nummer: " + number + "\n");
            return - 1;
        }
        return index;



    }



    void editContact() {
        int index = findContact();
//        if (index != 1) {
//            IO.print("Ny text: ");
//            String newText = scanner.nextLine();
//            contacts.set(index, newText);
//        }

        contacts.get(index).setName(readText(""));
        IO.println(contacts.get(index));

        showContacts();
    }




    void editName() {
        Contact contact = readContact();
        contact.setName(readText("Ändra namn: "));
        printContact(contact);
    }


    void renameName(Contact contact, String newName) {
        contact.setName(newName);
    }

    void editEmail() {
    }

    void editPhone() {

    }



    void showContactMenu() {
        IO.println("\n--ÄNDRA KONTAKT--");
        IO.println("1. Redigera namn.");
        IO.println("2. Redigera emailadress.");
        IO.println("3. Redigera telefonnummer.");
        IO.println("4. Avsluta");
        IO.print("Menyval: ");
    }







    void removeContact() {
        int index = findContact();
        if (index != - 1) {
            Contact removed = contacts.remove(index);
            IO.println("Raderad kontakt: " + removed);
        }

        showContacts();

    }




    String readNumber(String text) {
        IO.print(text);
        String number = scanner.nextLine();
        scanner.nextLine();
        return number;
    }





    void loadContacts() {
        if(!Files.exists(file)) {
            return;
        }
        try {
            String text = Files.readString(file);
            Contact[] array = gson.fromJson(text, Contact[].class);
            if (array == null) {
                return;
            }

            int skipped = 0;

            for (Contact contact : array) {
                if (contact.validate() == null) {
                    contacts.add(contact);
                } else {
                    skipped++;
                }
            }
            IO.println("Läste in " + contacts.size() + " användare.");
            if (skipped > 0) {
                IO.println("Hoppade över " + skipped + " användare med ogiltiga värden.");
            }
        } catch(IOException e) {
            IO.println("Kunde inte läsa: " + e.getMessage());
        } catch (JsonSyntaxException e) {
            IO.println("Trasig fil");
        }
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
