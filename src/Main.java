import models.Contact;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> contacts = new ArrayList<>();

    void beep() {

        contacts.add("Johanna");
        contacts.add("Laura");

        for (int i = 0; i < contacts.size(); i++) {
            IO.println(contacts.get(i));
        }
    }

    void main () {

        boolean running = true;

          while(running){
              showMenu();

              int choice = scanner.nextInt();

              switch(choice) {
                  case 1 -> addContact();
                  case 2 -> showContacts(contacts);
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




    Contact readContact() {
        String name = readText("Namn: ");
        String email = readText("Emailadress: ");
        String phone = readText("Mobilnummer: ");
        return new Contact(name, email, phone);
    }



    void printContact(Contact contact) {
        IO.println("Ny kontakt: " + contact.getName() + ", mejladress: " + contact.getEmail() + ", telefonnummer: " + contact.getPhone());
    }



    String readText(String question) {
        IO.print(question);
        return scanner.nextLine();
    }



    int readInt(String question) {
        IO.print(question);
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }

    void addContact() {
        IO.print("\033[H\033[2J");

//        while (true) {
//            IO.print("Ny kontakt. Skriv klar för att avsluta. ");
//            String blurb = scanner.nextLine();
//            if (blurb.equals("Klar")) {
//                break;
//            }
//            contacts.add(blurb);
//        }
//        IO.println("Du la till " + contacts.size() + " kontakter: " + contacts);
    }




    void showContacts(ArrayList<String> contacts) {
        IO.print("\033[H\033[2J");

        if (contacts.isEmpty()) {
            IO.println("Listan är tom.");
            return;
        }
        for (int i = 0; i < contacts.size(); i++) {
            IO.println((i + 1) + ". " + contacts.get(i));
        }

    }



    void findContact() {
        IO.print("\033[H\033[2J");


    }



    void editContact() {
        IO.print("\033[H\033[2J");

        boolean running = true;

        while(running){
            showContactMenu();

            int choice = scanner.nextInt();

            switch(choice) {
                case 1 -> editName();
                case 2 -> editEmail();
                case 3 -> editPhone();
                case 4 -> running = false;
                default ->IO.println("Gör ett menyval");
            }
        }

        IO.println("\nTillbaka till huvudmenyn. ");
    }




    void editName() {
        IO.print("\033[H\033[2J");
        Contact contact = readContact();
        contact.setName(readText("Ändra namn: "));
        printContact(contact);
    }

    void renameName(Contact contact, String newName) {
        IO.print("\033[H\033[2J");

        contact.setName(newName);
    }


    void editEmail() {
        IO.print("\033[H\033[2J");


    }



    void editPhone() {
        IO.print("\033[H\033[2J");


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
        IO.print("\033[H\033[2J");


    }

}
