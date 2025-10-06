package com.example.musichub;

import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

<<<<<<< Updated upstream
=======
import android.os.Parcelable;
>>>>>>> Stashed changes
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageReference;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageReference;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;




public class HomeScreen extends Fragment {

    View view;
    RecyclerView albumsRV, songsRV;
    AlbumAdapter albumsAdapter;
    SongsHomeAdapter songsAdapter;
    TextView seeMoreAlbumsButton;
    ProgressBar loading;

    ArrayList<AlbumModel> albums = new ArrayList<>();
    ArrayList<SongModel> allSongs = new ArrayList<>();

    ArrayList<AlbumModel> albums;
    ArrayList<SongModel> allSongs;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_home_screen, container, false);

        seeMoreAlbumsButton = view.findViewById(R.id.seeMoreAlbumsButton);
        loading = view.findViewById(R.id.loading);

        albumsRV = view.findViewById(R.id.albumRecyclerView);
        songsRV = view.findViewById(R.id.songAlbumRecyclerView);


        // For the albumsRV
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setOrientation(RecyclerView.HORIZONTAL);
        albumsRV.setLayoutManager(layoutManager);

        // Set padding to reduce the gap
        int horizontalPadding = getResources().getDimensionPixelSize(R.dimen.albums_rv_horizontal_padding);
        albumsRV.setPadding(0, 0, horizontalPadding, 0);
        albumsRV.setClipToPadding(false);

        // For the songsRV
        LinearLayoutManager layoutManager2 = new LinearLayoutManager(getContext());
        layoutManager2.setOrientation(RecyclerView.HORIZONTAL);
        songsRV.setLayoutManager(layoutManager2);

        // Set padding to reduce the gap
        int horizontalPadding2 = getResources().getDimensionPixelSize(R.dimen.songs_rv_horizontal_padding);
        songsRV.setPadding(0, 0, horizontalPadding2, 0);
        songsRV.setClipToPadding(false);

<<<<<<< Updated upstream
        // Load from storage
        loadMusicData();


        // Update RecyclerView adapter
        albumsAdapter = new AlbumAdapter(getContext(), albumList);
        albumsRV.setAdapter(albumsAdapter);
=======
>>>>>>> Stashed changes

        //get allsongs and all albums from intent if passed
        Bundle args = getArguments();
        if (args != null) {
            albums = args.<AlbumModel>getParcelableArrayList("allAlbums");
            allSongs = args.<SongModel>getParcelableArrayList("allSongs");

        }


        // Load from storage
        if (allSongs.size() != 0) {
            // To make the ProgressBar visible
            loading.setVisibility(View.VISIBLE);

            // Update RecyclerView adapter
            albumsAdapter = new AlbumAdapter(getContext(), albums);
            albumsRV.setAdapter(albumsAdapter);

            //do for songs adapter
            songsAdapter = new SongsHomeAdapter(getContext(), allSongs);
            songsRV.setAdapter(songsAdapter);

            // To make the ProgressBar visible
            loading.setVisibility(View.GONE);
            }


            seeMoreAlbumsButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle dataBundle = new Bundle();
                    dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));

                    replaceFragment(new AlbumsScreen(), dataBundle);
                }
            });


            return view;
        }


        private void replaceFragment (Fragment fragment, Bundle dataBundle){
            // Attach the data bundle to the fragment
            fragment.setArguments(dataBundle);

            // Begin the fragment transaction
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();

            // Replace the current fragment with the new one
            transaction.replace(R.id.frameFragment, fragment);

            // Add the transaction to the back stack for back navigation
            transaction.addToBackStack(null);

            // Commit the transaction
            transaction.commit();
        }



<<<<<<< Updated upstream
        return view;
    }

    private void loadMusicData() {

        // Reference to the root of your Firebase Storage
        FirebaseStorage storage =  FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference();
        // Reference to the root folder (artist folders are directly under the root)
        StorageReference rootRef = storageRef.getRoot();
        albums = new ArrayList<>();
        allSongs = new ArrayList<>();

        // Retrieve a list of all items (artist folders) under the root
        rootRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
            @Override
            public void onComplete(@NonNull Task<ListResult> artistTask) {
                if (artistTask.isSuccessful()) {
                    for (StorageReference artistRef : artistTask.getResult().getItems()) {
                        //artistRef -> /Arijit
                        String artistName = artistRef.getName();

                        // Retrieve a list of albums under the current artist
                        artistRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
                            @Override
                            public void onComplete(@NonNull Task<ListResult> albumTask) {

                                if (albumTask.isSuccessful()) {
                                    for (StorageReference albumRef : albumTask.getResult().getItems()) {
                                        // inside Arijit folder -> /Arijit Collection Album
                                        String albumNameTemp = albumRef.getName();
                                        String albumName = albumNameTemp.substring(0, albumNameTemp.length() - 1); // Remove the trailing slash


                                        // Get the album cover URL
                                        StorageReference albumCoverRef = albumRef.child("album cover.jpeg");
                                        albumCoverRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                            @Override
                                            public void onComplete(@NonNull Task<Uri> albumCoverTask) {
                                                if (albumCoverTask.isSuccessful()) {
                                                    String albumCoverUrl = albumCoverTask.getResult().toString();

                                                    // Create an AlbumModel and store this information
                                                    AlbumModel album = new AlbumModel(albumName, artistName, albumCoverUrl);

                                                    // Retrieve a list of songs under the current album
                                                    albumRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
                                                        @Override
                                                        public void onComplete(@NonNull Task<ListResult> songTask) {
                                                            if (songTask.isSuccessful()) {
                                                                // Songs array List
                                                                ArrayList<SongModel> songs = new ArrayList<>();

                                                                for (StorageReference songRef : songTask.getResult().getItems()) {
                                                                    // Songs inside Album /Heeriye etc
                                                                    String songRefName = songRef.getName();
                                                                    // to prevent picking the album cover again
                                                                    if (songRefName.endsWith("/")) {
                                                                        String songName = songRefName.substring(0, songRefName.length() - 1);

                                                                        // Get the song cover URL
                                                                        StorageReference songCoverRef = songRef.child("song cover.jpeg");
                                                                        songCoverRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                                                            @Override
                                                                            public void onComplete(@NonNull Task<Uri> songCoverTask) {
                                                                                if (songCoverTask.isSuccessful()) {
                                                                                    String songCoverUrl = songCoverTask.getResult().toString();

                                                                                    // Now you have songName, artistName, and songCoverUrl
                                                                                    // Create a SongModel and store this information
                                                                                    SongModel song = new SongModel(songName, artistName, songCoverUrl);
                                                                                    // Download the actual song file (.mp3)
                                                                                    StorageReference songFileRef = songRef.child(songName + ".mp3");
                                                                                    // Get the download URL of the song without downloading it locally
                                                                                    songFileRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                                                                        @Override
                                                                                        public void onComplete(@NonNull Task<Uri> songTask) {
                                                                                            if (songTask.isSuccessful()) {
                                                                                                // File URL obtained successfully
                                                                                                String songUrl = songTask.getResult().toString();

                                                                                                // Set the URL in the SongModel
                                                                                                song.setSongUrl(songUrl);

                                                                                                // Add the song to your list or perform further actions
                                                                                                songs.add(song);
                                                                                                //global song list
                                                                                                allSongs.add(song);

                                                                                            }
                                                                                            else {
                                                                                                // Handle the case where obtaining the download URL fails
                                                                                                Log.e("Firebase", "Error getting song URL", songTask.getException());
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                }
                                                                                else {
                                                                                    Log.e("Firebase", "Error getting song cover URL", songCoverTask.getException());
                                                                                }
                                                                            }
                                                                        });
                                                                    }

                                                                    //add the songs to album
                                                                    album.setSongCount(songs.size());
                                                                    album.setAlbumSongs(songs);
                                                                }

                                                                albums.add(album);
                                                            }
                                                            else {
                                                                Log.e("Firebase", "Error listing songs", songTask.getException());
                                                            }
                                                        }

                                                    });


                                                }
                                                else {
                                                    Log.e("Firebase", "Error getting album cover URL", albumCoverTask.getException());
                                                }

                                            }
                                        });
                                    }
                                }
                                else {
                                    Log.e("Firebase", "Error listing albums", albumTask.getException());
                                }
                            }
                        });

                    }

                }
                else {
                    Log.e("Firebase", "Error listing artists", artistTask.getException());
                }
            }
        });

        // Data Loaded



    }
=======
>>>>>>> Stashed changes
}