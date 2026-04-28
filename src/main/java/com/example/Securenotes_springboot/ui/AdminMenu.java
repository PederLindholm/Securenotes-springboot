package com.example.Securenotes_springboot.ui;

import com.example.Securenotes_springboot.model.Note;
import com.example.Securenotes_springboot.model.User;
import com.example.Securenotes_springboot.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Scanner;

@Component
public class AdminMenu {

    @Autowired
    private NoteService noteService;

    private Scanner scanner = new Scanner(System.in);

    public void show(User user) {
        while (true) {
            System.out.println("\nAdmin Meny");
            System.out.println("1. Visa alla notes");
            System.out.println("2. Radera en note");
            System.out.println("3. Logga ut");
            System.out.print("Välj: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> showAllNotes();
                case "2" -> deleteAnyNoteMenu();
                case "3" -> {
                    System.out.println("Loggar ut");
                    return;
                }
                default -> System.out.println("Ogiltigt val försök igen!");
            }
        }
    }

    private void showAllNotes() {
        List<Note> notes = noteService.getAllNotes();
        if (notes.isEmpty()) {
            System.out.println("Inga notes i systemet!");
        } else {
            System.out.println("\nAlla notes");
            for (Note note : notes) {
                System.out.println("ID: " + note.getId());
                System.out.println("Användare: " + note.getUser().getUsername());
                System.out.println("Titel: " + note.getTitle());
                System.out.println("Innehåll: " + note.getContent());
                System.out.println("---------------");
            }
        }
    }

    private void deleteAnyNoteMenu() {
        showAllNotes();
        System.out.print("Ange ID på note du vill radera: ");
        Long noteId = Long.parseLong(scanner.nextLine());

        String result = noteService.deleteAnyNote(noteId);
        System.out.println(result);
    }
}