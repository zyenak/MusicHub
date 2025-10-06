package com.example.musichub;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class PlayingMusicScreen extends AppCompatActivity {
    ImageView backButton, queueButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playing_music_screen);
        backButton =  findViewById(R.id.backButton);
        queueButton = findViewById(R.id.queueButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        queueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PlayingMusicScreen.this, QueueScreen.class);
                startActivity(intent);
            }
        });
    }
}