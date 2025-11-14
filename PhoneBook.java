import java.io.*;
import java.util.Scanner;

public class PhoneBook {

    enum Menu {
        ADD(1), SEARCH(2), DISPLAY(3), EXIT(4);

        int choice;
        Menu(int choice) { this.choice = choice; }
        static Menu fromInt(int c) {
            for (Menu m : Menu.values()) {
                if (m.choice == c) return m;
            }
            return null;
        }
    }

    static final String FILE_NAME = "contacts.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



        while (true) {
            System.out.println("\n1. add contact");
            System.out.println("2. search contact");
            System.out.println("3. display all contacts");
            System.out.println("4. exit");
            System.out.print("enter choice: ");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("invalid input");
                continue;
            }

            Menu choice = Menu.fromInt(ch);
            if (choice == null) {
                System.out.println("invalid choice");
                continue;
            }

            switch (choice) {
                case ADD -> addContact(sc);
                case SEARCH -> searchContact(sc);
                case DISPLAY -> displayContacts();
                case EXIT -> {
                    System.out.println("thank you");
                    sc.close();
                    return;
                }
            }
        }
    }

    static void addContact(Scanner sc) {
        System.out.print("enter name: ");
        String name = sc.nextLine().trim();
        System.out.print("enter phone: ");
        String phone = sc.nextLine().trim();

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(name + "," + phone + "\n");
            System.out.println("contact added.");
        } catch (IOException e) {
            System.out.println("error saving contact.");
        }
    }

    static void searchContact(Scanner sc) {
        System.out.print("enter name to search: ");
        String searchName = sc.nextLine().trim();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[0].equalsIgnoreCase(searchName)) {
                    System.out.println("Found: " + parts[0] + " - " + parts[1]);
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("no contacts found");
        }

        if (!found) System.out.println("contact not found");
    }

    static void displayContacts() {
        System.out.println("all contacts");

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean empty = true;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    System.out.println(parts[0] + " : " + parts[1]);
                    empty = false;
                }
            }
            if (empty) System.out.println("no contacts found");
        } catch (IOException e) {
            System.out.println("no contacts found");
        }
    }
}
