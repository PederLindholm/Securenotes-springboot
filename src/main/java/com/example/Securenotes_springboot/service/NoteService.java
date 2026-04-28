package com.example.Securenotes_springboot.service;

import com.example.Securenotes_springboot.model.Note;
import com.example.Securenotes_springboot.model.User;
import com.example.Securenotes_springboot.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public void createNote(String title, String content, User user){
        Note note = new Note();
        note.setTitle(title);
        note.setContent(content);
        note.setUser(user);
        noteRepository.save(note);
        System.out.println("Note skapad");
    }
    public List<Note> getNotesByUser(User user){
        return noteRepository.findByUser(user);
    }
    public String deleteNote(Long noteId, User user) {
        Optional<Note> note = noteRepository.findById(noteId);
        if (note.isEmpty()) {
            return "Note hittades inte!";
        }
        if (!note.get().getUser().getId().equals(user.getId())) {
            return "Du har ingen note med vald ID!";
        }
        noteRepository.deleteById(noteId);
        return "Note raderad!";
    }

    public String updateNote(Long noteId, User user, String newTitle, String newContent) {
        Optional<Note> note = noteRepository.findById(noteId);
        if (note.isEmpty()) {
            return "Note hittades inte!";
        }
        if (!note.get().getUser().getId().equals(user.getId())) {
            return "Du kan bara ändra dina egna notes!";
        }
        note.get().setTitle(newTitle);
        note.get().setContent(newContent);
        noteRepository.save(note.get());
        return "Note uppdaterad!";
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public String deleteAnyNote(Long noteId) {
        Optional<Note> note = noteRepository.findById(noteId);
        if (note.isEmpty()) {
            return "Note hittades inte!";
        }
        noteRepository.deleteById(noteId);
        return "Note raderad!";
    }

}
