package br.com.uemg.prog3.MeuDiario.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.sql.Struct;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import br.com.uemg.prog3.MeuDiario.R;
import br.com.uemg.prog3.MeuDiario.model.Note;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.VH> {

    public interface OnItemClick {
        void onClick(Note note);
        void onLongClick(Note note);
    }

    private final List<Note> data = new ArrayList<>();
    private final OnItemClick listener;

    public NoteAdapter(OnItemClick listener){
        this.listener = listener;
    }

    public void submitList(List<Note> notes){
        data.clear();
        if(notes != null) data.addAll(notes);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new VH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Note note = data.get(position);
        holder.tvTitle.setText(note.title);
        holder.tvContent.setText(note.content);
        String dateS = note.createAt != null ? DateFormat.getDateTimeInstance().format(note.createAt) : "";
        holder.tvDate.setText(dateS);
        holder.itemView.setOnClickListener(v-> listener.onClick(note));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(note);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvDate;
        VH(@NonNull View itemView){
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
