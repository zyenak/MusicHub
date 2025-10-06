package com.example.musichub;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import java.util.ArrayList;

public class QueueScreen extends AppCompatActivity {
    ImageView backButton;
    ArrayList<SongModel> songList;
    QueueSongAdapter songAdapter;
    RecyclerView playlistRV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_queue_screen);

        backButton = findViewById(R.id.backButton);
        playlistRV = findViewById(R.id.playlistRecyclerView);
        songList = new ArrayList<>();

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        LinearLayoutManager layoutManager2 = new LinearLayoutManager(this);
        layoutManager2.setOrientation(RecyclerView.VERTICAL);
        playlistRV.setLayoutManager(layoutManager2);

        songAdapter = new QueueSongAdapter(QueueScreen.this, songList);
        playlistRV.setAdapter(songAdapter);
    }
}