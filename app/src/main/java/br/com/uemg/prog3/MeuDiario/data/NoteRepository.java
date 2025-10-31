package br.com.uemg.prog3.MeuDiario.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import br.com.uemg.prog3.MeuDiario.model.Note;

public class NoteRepository {

    private final NoteDao noteDao;
    private final LiveData<List<Note>> allNotes;
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public NoteRepository(Application app){
        AppDatabase db = AppDatabase.getInstance(app);
        noteDao = db.noteDao();
        allNotes = noteDao.getAll();
    }

    public LiveData<List<Note>> getAllNotes(){
        return this.allNotes;
    }

    public void insert(Note note){
        io.execute(() -> noteDao.insert(note));
    }
    public void update(Note note){
        io.execute(() -> noteDao.update(note));
    }
    public void delete(Note note){
        io.execute(() -> noteDao.delete(note));
    }

}
