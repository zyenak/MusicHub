package com.example.musichub;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;


public class PlaylistScreen extends Fragment {

    ArrayList<SongModel> songList;
    QueueSongAdapter songAdapter;
    RecyclerView playlistRV;
    View view;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_playlist_screen, container, false);

        playlistRV = view.findViewById(R.id.playlistRecyclerView);
        songList = new ArrayList<>();

        LinearLayoutManager layoutManager2 = new LinearLayoutManager(getContext());
        layoutManager2.setOrientation(RecyclerView.VERTICAL);
        playlistRV.setLayoutManager(layoutManager2);

        songAdapter = new QueueSongAdapter(getContext(), songList);
        playlistRV.setAdapter(songAdapter);


        return view;
    }
}