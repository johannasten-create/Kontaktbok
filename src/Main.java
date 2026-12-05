//import models.Contact;
import java.util.Scanner;

public class Main {
    Scanner scanner = new Scanner(System.in);

    void main () {
        boolean running = true;

        while(running){
            IO.println("1. Skapa kontakt");
            IO.println("2. Visa alla kontakter");
            IO.println("3. Avsluta");

            int choice = scanner.nextInt();

            switch(choice) {
                case 1 -> IO.println("Kontakt");
                case 2 -> IO.println("Visa");
                case 3 -> running = false;
                default ->IO.println("Gör ett menyval");
            }


        }
    }

}
