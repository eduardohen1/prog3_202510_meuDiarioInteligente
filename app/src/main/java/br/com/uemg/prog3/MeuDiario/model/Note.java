package br.com.uemg.prog3.MeuDiario.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "notes")
public class Note {

    @PrimaryKey(autoGenerate = true)
    public long id;
    @ColumnInfo(name = "title")
    public String title;
    @ColumnInfo(name = "content")
    public String content;
    @ColumnInfo(name = "created_at")
    public Date createAt;

    public Note(String title, String content, Date createAt){
        this.title = title;
        this.content = content;
        this.createAt = createAt;
    }

}
