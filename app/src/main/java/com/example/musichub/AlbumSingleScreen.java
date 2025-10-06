package com.example.musichub;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class AlbumSingleScreen extends Fragment {
    View view;
    List<SongModel> songList;
    RecyclerView albumsRV;
    PlaylistSongAdapter albumsAdapter;
    AlbumModel album = new AlbumModel();
    ImageView albumCoverImg, backButton;
    TextView albumTitle;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_album_single_screen, container, false);

        Bundle args = getArguments();
        if (args != null) {
            album = args.<AlbumModel>getParcelable("selectedAlbum");

        }

        songList = new ArrayList<>(album.getAlbumSongs());
        albumsRV = view.findViewById(R.id.albumRecyclerView);
        albumCoverImg = view.findViewById(R.id.albumCoverImg);
        albumTitle = view.findViewById(R.id.albumTitle);
        backButton =  view.findViewById(R.id.backButton);

        //set album title
        albumTitle.setText(album.getArtistName());

        //set dp
        Picasso.get().load(album.getAlbumCover()).into(albumCoverImg);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setOrientation(RecyclerView.VERTICAL);
        albumsRV.setLayoutManager(layoutManager);
        // Set padding to reduce the gap
        int padding = getResources().getDimensionPixelSize(R.dimen.playlist_rv_vertical_padding);
        albumsRV.setPadding(0, 0, 0, padding);
        albumsRV.setClipToPadding(false);

        // Update RecyclerView adapter
        albumsAdapter = new PlaylistSongAdapter(getContext(), songList);
        albumsRV.setAdapter(albumsAdapter);


        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Inside Fragment B
                FragmentTransaction transaction = getParentFragmentManager().beginTransaction();

                // Pop the back stack to go back to previous Fragment
                getParentFragmentManager().popBackStack();

                // Commit the transaction
                transaction.commit();

            }
        });


        return view;
    }
}