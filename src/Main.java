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
    Path file = Path.of("contacts.json");
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    Scanner scanner = new Scanner(System.in);
    ArrayList<Contact> contacts = new ArrayList<>();
    boolean isRunning = true;


    void main() {

        loadUsers();
        while(isRunning) {
            showMenu();

            int choice = readNumber("Val: ");

            switch(choice) {
                case 1 -> addContact();
                case 2 -> showContacts();
                case 3 -> editContacts();
                case 4 -> deleteContact();
                case 0 -> isRunning = false;
                default -> IO.println("Okänt val");
            }
        }
    }

    void showMenu() {
        IO.println("Kontaktbok");
        IO.println("1. Skapa en ny kontakt");
        IO.println("2. Visa kontakter");
        IO.println("3. Redigera en kontakt");
        IO.println("4. Ta bort en kontakt");
        IO.println("0. Avsluta");
    }

    void addContact() {
        showTitle("Lägg till en kontakt");

        String firstName = readFirstName();
        String lastName = readLastName();
        String email = readEmail();
        String phoneNumber = readPhoneNumber();

        contacts.add(new Contact(firstName, lastName, email, phoneNumber));
        IO.println(firstName + " har lagts till.");
        saveUsers();
    }

    void showContacts() {



        if (hasEmptyContactList()) {
            return;
        }


        IO.println("Alla kontakter:");


        for (int i = 0; i < contacts.size(); i++) {
            IO.println((i + 1) + ". " + contacts.get(i));
        }
    }

    String readText(String question) {
        IO.print(question);
        return scanner.nextLine().trim();

    }

    int readNumber(String question) {
       while(true) {
           String input = readText(question);
           try {
               return Integer.parseInt(input);
           } catch(NumberFormatException e) {
               IO.println("Endast siffror tillåtna.");
           }
       }
    }

    void showTitle(String title) {
        IO.println(title);
    }

    void editContacts() {

        if (hasEmptyContactList()) {
            return;
        }

        while(true) {
            IO.println("Välj kontakt att redigera i listan: ");
            for (int i = 0; i < contacts.size(); i++) {
                IO.println((i + 1) + ". " + contacts.get(i));
            }

            int choice = readNumber("Val (Tryck 0. återgå till menyn): ");
            if (choice == 0) {
                return;
            }
            try {
                Contact editContact = contacts.get(choice - 1);

                String newFirstName = readText("Förnamn (lämna tomt om du inte vill ändra): ");
                editContact.setFirstName(newFirstName);

                String newLastName = readText("Efternamn (lämna tomt om du inte vill ändra): ");
                editContact.setLastName(newLastName);

                while (true) {
                    String newEmail = readText("Email (lämna tomt om du inte vill ändra): ");

                    try {
                        editContact.setEmail(newEmail);
                        return;
                    } catch (IllegalArgumentException e) {
                        IO.println(e.getMessage());
                    }
                }

            } catch (IndexOutOfBoundsException e) {
                IO.println("Ange ett nummer mellan 1 och " + contacts.size());


            }
        }
    }

    String readFirstName() {
        while(true) {
            String firstName = readText("Förnamn: ");
            String error = Contact.validateName(firstName);

            if (error == null) {
                return firstName;
            }
            IO.println(error);
        }
    }

    String readPhoneNumber() {
        while(true) {
            String phoneNumber = readText("Telefonnummer: ");
            String error = Contact.validatePhoneNumber(phoneNumber);

            if(error == null) {
                return phoneNumber;
            }
            IO.println(error);
        }
    }

    String readLastName() {
        while(true) {
            String lastName = readText("Efternamn: ");
            String error = Contact.validateName(lastName);

            if (error == null) {
                return lastName;
            }
            IO.println(error);
        }
    }

    String readEmail() {

        while(true) {
            String email = readText("Email:");
            String error = Contact.validateEmail(email);

            if (error == null) {
                return email;
            }
            IO.println(error);
        }
    }

    boolean hasEmptyContactList() {
        if (contacts.isEmpty()) {
            IO.println("Listan är tom!");
            return true;
        }
        return false;
    }

    void loadUsers () {
        if(!Files.exists(file)) {
            return;
        }
        try {
            String text = Files.readString(file);
            Contact[] array = gson.fromJson(text, Contact[].class);
            for (Contact contact : array) {
                contacts.add(contact);
            }

        } catch (IOException e) {
            IO.println("kunde inte läsa filer");

        }

    }

    void saveUsers () {
        try {
         Files.writeString(file, gson.toJson(contacts));
            IO.println("Sparade " + contacts.size() + " användare.");

        }catch(IOException e) {
            IO.println("Kunde inte spara.");

        }

    }

    void deleteContact() {

        if (hasEmptyContactList()) {
            return;
        }
        while(true) {
        IO.println("Välj kontakt att radera i listan: ");
        for (int i = 0; i < contacts.size(); i++) {
            IO.println((i + 1) + ". " + contacts.get(i));
        }

        int choice = readNumber("Val (Tryck 0. återgå till menyn): ");
        if (choice == 0) {
            return;

        }

            try {
                Contact removeContact = contacts.remove(choice - 1);
                if (removeContact != null) {
                    IO.println("Kontakten har tagits bort");
                    return;
                }

            } catch (IndexOutOfBoundsException e) {
                IO.println("Ange ett nummer mellan 1 och " + contacts.size());

            }
        }


    }
}