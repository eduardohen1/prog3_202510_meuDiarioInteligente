package br.com.uemg.prog3.MeuDiario;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Date;

import br.com.uemg.prog3.MeuDiario.data.NoteViewModel;
import br.com.uemg.prog3.MeuDiario.model.Note;
import br.com.uemg.prog3.MeuDiario.ui.NoteAdapter;

public class MainActivity extends AppCompatActivity {

    private static final int REQ_NEW_NOTE = 1001;
    private NoteViewModel noteViewModel;
    private NoteAdapter noteAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.rvNotes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        noteAdapter = new NoteAdapter(new NoteAdapter.OnItemClick() {
            @Override
            public void onClick(Note note) {
                Toast.makeText(MainActivity.this, note.title, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onLongClick(Note note) {
                noteViewModel.delete(note);
                Toast.makeText(MainActivity.this, "Nota excluída", Toast.LENGTH_SHORT).show();
            }
        });
        recyclerView.setAdapter(noteAdapter);

        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        noteViewModel.getNotes().observe(this, noteAdapter::submitList);

        FloatingActionButton floatingActionButton = findViewById(R.id.fabAdd);
        floatingActionButton.setOnClickListener( v -> {
            Intent intent = new Intent(this, NewNote.class);
            startActivityForResult(intent, REQ_NEW_NOTE);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == REQ_NEW_NOTE && resultCode == RESULT_OK && data != null){
            String title = data.getStringExtra("title");
            String content = data.getStringExtra("content");
            noteViewModel.insert(new Note(title, content, new Date()));
        }
    }
}