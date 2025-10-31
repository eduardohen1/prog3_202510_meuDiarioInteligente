package br.com.uemg.prog3.MeuDiario.data;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import br.com.uemg.prog3.MeuDiario.model.Note;

public class NoteViewModel extends AndroidViewModel {

    private final NoteRepository noteRepository;
    private final LiveData<List<Note>> notes;

    public NoteViewModel(@NonNull Application application){
        super(application);
        noteRepository = new NoteRepository(application);
        notes = noteRepository.getAllNotes();
    }

    public LiveData<List<Note>> getNotes(){
        return this.notes;
    }

    public void insert(Note n) {
        noteRepository.insert(n);
    }

    public void update(Note n){
        noteRepository.update(n);
    }

    public void delete(Note n){
        noteRepository.delete(n);
    }

}
