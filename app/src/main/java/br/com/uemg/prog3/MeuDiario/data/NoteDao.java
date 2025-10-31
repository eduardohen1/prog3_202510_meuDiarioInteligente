package br.com.uemg.prog3.MeuDiario.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import br.com.uemg.prog3.MeuDiario.model.Note;

@Dao
public interface NoteDao {

    @Query("SELECT * FROM notes ORDER BY created_at DESC")
    LiveData<List<Note>> getAll();

    @Insert
    long insert(Note note);
    @Update
    int update(Note note);
    @Delete
    int delete(Note note);
}
