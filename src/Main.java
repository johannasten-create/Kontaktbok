import models.Contact;
import java.util.Scanner;

public class Main {
    Scanner scanner = new Scanner(System.in);

    void main () {

        boolean running = true;

          while(running){
              showMenu();

              int choice = scanner.nextInt();

              switch(choice) {
                  case 1 -> readContact();
                  case 2 -> showAll();
                  case 3 -> showContact();
                  case 4 -> editContact();
                  case 5 -> removeContact();
                  case 6 -> running = false;
                  default ->IO.println("Gör ett menyval");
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
          IO.println("5. Avsluta");
          IO.print("Menyval: ");
      }



    Contact readContact() {
        Contact contact = new Contact();
        contact.name = readText("Namn: ");
        contact.email = readText("Emailadress: ");
        contact.mobile = readInt("Mobilnummer: ");
        return contact;
    }

    void printContact(Contact contact) {
        IO.println("Ny kontakt: " + contact.name + ", mejladress: " + contact.email + ", nummer: " + contact.mobile);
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

    }

    void showAll() {

    }

    void showContact() {

    }

    void editContact() {

    }

    void removeContact() {

    }

}
