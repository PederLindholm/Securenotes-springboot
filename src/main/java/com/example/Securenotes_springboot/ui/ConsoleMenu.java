package com.example.Securenotes_springboot.ui;

import com.example.Securenotes_springboot.model.Note;
import com.example.Securenotes_springboot.model.User;
import com.example.Securenotes_springboot.service.NoteService;
import com.example.Securenotes_springboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class ConsoleMenu implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private NoteService noteService;

    @Autowired
    private AdminMenu adminMenu;

    private Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        while (true) {
            System.out.println("\nVad vill du göra?");
            System.out.println("1. Registrera");
            System.out.println("2. Logga in");
            System.out.println("3. Avsluta");
            System.out.print("Välj: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> registerMenu();
                case "2" -> loginMenu();
                case "3" -> {
                    System.out.println("Hejdå!");
                    System.exit(0);
                }
                default -> System.out.println("Ogiltigt val, försök igen!");
            }
        }
    }

    private void registerMenu() {
        System.out.print("Användarnamn: ");
        String username = scanner.nextLine();
        System.out.print("Lösenord: ");
        String password = scanner.nextLine();

        String result = userService.registerUser(username, password);
        System.out.println(result);
    }

    private void loginMenu() {
        System.out.print("Användarnamn: ");
        String username = scanner.nextLine();
        System.out.print("Lösenord: ");
        String password = scanner.nextLine();

        Optional<User> user = userService.loginUser(username, password);
        if (user.isPresent()) {
            System.out.println("Inloggad");
            if (user.get().getRole().equals("ADMIN")) {
                adminMenu.show(user.get());
            } else {
                userMenu(user.get());
            }
        } else {
            System.out.println("Fel användarnamn eller lösenord!");
        }
    }

    private void userMenu(User user) {
        while (true) {
            System.out.println("\nVälkommer " + user.getUsername() + " vad vill du göra?");
            System.out.println("1. Skapa note");
            System.out.println("2. Visa mina notes");
            System.out.println("3. Ändra note");
            System.out.println("4. Radera note");
            System.out.println("5. Ändra lösenord");
            System.out.println("6. Logga ut");
            System.out.print("Välj: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> createNoteMenu(user);
                case "2" -> showNotes(user);
                case "3" -> updateNoteMenu(user);
                case "4" -> deleteNoteMenu(user);
                case "5" -> changePasswordMenu(user);
                case "6" -> {
                    System.out.println("Loggar ut...");
                    return;
                }
                default -> System.out.println("Ogiltigt val, försök igen!");
            }
        }
    }

    private void createNoteMenu(User user) {
        System.out.print("Titel: ");
        String title = scanner.nextLine();
        System.out.print("Innehåll: ");
        String content = scanner.nextLine();
        noteService.createNote(title, content, user);
    }

    private void showNotes(User user) {
        List<Note> notes = noteService.getNotesByUser(user);
        if (notes.isEmpty()) {
            System.out.println("Du har inga notes ännu!");
        } else {
            System.out.println("\nDina notes");
            for (Note note : notes) {
                System.out.println("ID: " + note.getId());
                System.out.println("Titel: " + note.getTitle());
                System.out.println("Innehåll: " + note.getContent());
                System.out.println("---------------");
            }
        }
    }
    private void changePasswordMenu(User user) {
        System.out.print("Nuvarande lösenord: ");
        String oldPassword = scanner.nextLine();
        System.out.print("Nytt lösenord: ");
        String newPassword = scanner.nextLine();

        String result = userService.changePassword(user, oldPassword, newPassword);
        System.out.println(result);
    }

    private void updateNoteMenu(User user) {
        showNotes(user);
        System.out.print("Ange ID på note du vill ändra: ");
        Long noteId = Long.parseLong(scanner.nextLine());
        System.out.print("Ny titel: ");
        String newTitle = scanner.nextLine();
        System.out.print("Nytt innehåll: ");
        String newContent = scanner.nextLine();

        String result = noteService.updateNote(noteId, user, newTitle, newContent);
        System.out.println(result);
    }

    private void deleteNoteMenu(User user) {
        showNotes(user);
        System.out.print("Ange ID på note du vill radera: ");
        Long noteId = Long.parseLong(scanner.nextLine());

        String result = noteService.deleteNote(noteId, user);
        System.out.println(result);
    }

}