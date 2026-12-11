import models.Contact;

import java.util.ArrayList;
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
                  case 3 -> findContact();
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
          IO.println("5. Ta bort kontakt");
          IO.println("6. Avsluta");
          IO.print("Menyval: ");
      }




    Contact readContact() {
        String name = readText("Namn: ");
        String email = readText("Emailadress: ");
        int mobile = readInt("Mobilnummer: ");
        return new Contact(name, email, mobile);
    }



    void printContact(Contact contact) {
        IO.println("Ny kontakt: " + contact.getName() + ", mejladress: " + contact.getEmail() + ", telefonnummer: " + contact.getMobile());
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



    void showAll() {

    }



    void findContact() {

    }



    void editContact() {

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

    }

}
