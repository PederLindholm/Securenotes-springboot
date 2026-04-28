package com.example.Securenotes_springboot.repository;
import com.example.Securenotes_springboot.model.Note;
import com.example.Securenotes_springboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Locale;

@Repository
public interface NoteRepository  extends JpaRepository<Note, Long>{
    List<Note>findByUser(User user);
}
