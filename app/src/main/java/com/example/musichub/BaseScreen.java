package com.example.musichub;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageReference;

import java.util.ArrayList;
import java.util.List;

public class BaseScreen extends AppCompatActivity {

    ImageView homeButton, searchButton, playlistButton, profileButton;
    LinearLayout playingSong;
    TextView homeText, searchText, playlistText, profileText;
    ArrayList<AlbumModel> albums = new ArrayList<>();
    ArrayList<SongModel> allSongs = new ArrayList<>();
    ProgressBar loading;
    private static final int TOTAL_SONGS = 8;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base_screen);

        homeButton = findViewById(R.id.homeImg);
        searchButton =  findViewById(R.id.searchImg);
        playlistButton =  findViewById(R.id.playlistImg);
        profileButton =  findViewById(R.id.profileImg);
        playingSong = findViewById(R.id.playingSongLL);
        homeText = findViewById(R.id.homeText);
        searchText = findViewById(R.id.searchText);
        playlistText = findViewById(R.id.playlistText);
        profileText = findViewById(R.id.homeText);


        loadMusicData();

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Bundle dataBundle = new Bundle();
                dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));

                replaceFragment(new HomeScreen(), dataBundle);
            }
        });

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle dataBundle = new Bundle();
                dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));

                replaceFragment(new SearchScreen(), dataBundle);
            }
        });

        playlistButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle dataBundle = new Bundle();
                dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));

                replaceFragment(new PlaylistScreen(), dataBundle);
            }
        });

        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle dataBundle = new Bundle();
                dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));

                replaceFragment(new profile(), dataBundle);
            }
        });

        playingSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(BaseScreen.this, PlayingMusicScreen.class);
                startActivity(intent);
            }
        });
        
    }


    private void loadMusicData() {

        loading = findViewById(R.id.loading);


        // To make the ProgressBar visible
        loading.setVisibility(View.VISIBLE);


        Toast.makeText(BaseScreen.this, "Loading Music", Toast.LENGTH_SHORT).show();

        // Reference to the root of your Firebase Storage
        FirebaseStorage storage =  FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference();
        // Reference to the root folder (artist folders are directly under the root)
        StorageReference rootRef = storageRef.getRoot();

        // Retrieve a list of all items (artist folders) under the root
        rootRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
                    @Override
                    public void onComplete(@NonNull Task<ListResult> artistTask) {

                        if (artistTask.isSuccessful()) {

                            List<StorageReference> directories = artistTask.getResult().getPrefixes();
                            for (StorageReference artistRef : directories) {
                                //artistRef -> /Arijit
                                String artistName = artistRef.getName();
                                Log.d("Firebase", "Artist: " + artistName);

                                // Retrieve a list of albums under the current artist
                                artistRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
                                    @Override
                                    public void onComplete(@NonNull Task<ListResult> albumTask) {

                                        if (albumTask.isSuccessful()) {
                                            List<StorageReference> directories = albumTask.getResult().getPrefixes();
                                            for (StorageReference albumRef : directories) {
                                                // inside Arijit folder -> /Arijit Collection Album
                                                String albumName = albumRef.getName();
                                                Log.d("Firebase", "Album name: " + albumName);


                                                // Get the album cover URL
                                                StorageReference albumCoverRef = albumRef.child("album cover.jpg");
                                                albumCoverRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                                    @Override
                                                    public void onComplete(@NonNull Task<Uri> albumCoverTask) {
                                                        if (albumCoverTask.isSuccessful()) {
                                                            String albumCoverUrl = albumCoverTask.getResult().toString();

                                                            Log.d("Firebase", "Album cover: " + albumCoverUrl);

                                                            // Create an AlbumModel and store this information
                                                            AlbumModel album = new AlbumModel(albumName, artistName, albumCoverUrl);

                                                            // Retrieve a list of songs under the current album
                                                            albumRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
                                                                @Override
                                                                public void onComplete(@NonNull Task<ListResult> songTask) {
                                                                    if (songTask.isSuccessful()) {
                                                                        // Songs array List
                                                                        ArrayList<SongModel> songs = new ArrayList<>();

                                                                        List<StorageReference> directories = songTask.getResult().getPrefixes();
                                                                        for (StorageReference songRef : directories) {
                                                                            // Songs inside Album /Heeriye etc
                                                                            String songName = songRef.getName();

                                                                            //Toast.makeText(getContext(), "song folder: " + songRefName, Toast.LENGTH_SHORT).show();
                                                                            Log.d("Firebase", "Song folder/name: " + songName);

                                                                            // Get the song cover URL
                                                                            StorageReference songCoverRef = songRef.child("song cover.jpg");
                                                                            songCoverRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                                                                @Override
                                                                                public void onComplete(@NonNull Task<Uri> songCoverTask) {
                                                                                    if (songCoverTask.isSuccessful()) {
                                                                                        String songCoverUrl = songCoverTask.getResult().toString();
                                                                                        Log.d("Firebase", "Song cover: " + songCoverUrl);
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

                                                                                                    Log.d("Firebase", "Song Url: " + songUrl);


                                                                                                    // Set the URL in the SongModel
                                                                                                    song.setSongUrl(songUrl);

                                                                                                    // Add the song to your list or perform further actions
                                                                                                    songs.add(song);
                                                                                                    //global song list
                                                                                                    allSongs.add(song);

                                                                                                    Log.d("Firebase", "Song size: " + songs.size());
                                                                                                    Log.d("Firebase", "All Song size: " + allSongs.size());


                                                                                                    //add the songs to album
                                                                                                    album.setSongCount(songs.size());
                                                                                                    album.setAlbumSongs(songs);
                                                                                                    Log.d("Firebase", album.getAlbumName() + " album song count: " + album.getSongCount());

                                                                                                    if (allSongs.size() >= TOTAL_SONGS) {


                                                                                                        //from start
                                                                                                        Bundle dataBundle = new Bundle();
                                                                                                        dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                                                                                                        dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));


                                                                                                        // To make the ProgressBar gone
                                                                                                        loading.setVisibility(View.GONE);

                                                                                                        replaceFragment(new HomeScreen(), dataBundle);
                                                                                                    }


                                                                                                }
                                                                                                else {
                                                                                                    // Handle the case where obtaining the download URL fails
                                                                                                    Log.e("Firebase", "Error getting song URL", songTask.getException());
                                                                                                    // To make the ProgressBar gone
                                                                                                    loading.setVisibility(View.GONE);
                                                                                                }
                                                                                            }
                                                                                        });
                                                                                    }
                                                                                    else {
                                                                                        Log.e("Firebase", "Error getting song cover URL", songCoverTask.getException());
                                                                                        // To make the ProgressBar gone
                                                                                        loading.setVisibility(View.GONE);
                                                                                    }
                                                                                }
                                                                            });
                                                                        }

                                                                        albums.add(album);
                                                                        Log.d("Firebase",  "total albums: " + albums.size());

                                                                    }
                                                                    else {
                                                                        Log.e("Firebase", "Error listing songs", songTask.getException());
                                                                        // To make the ProgressBar gone
                                                                        loading.setVisibility(View.GONE);
                                                                    }
                                                                }

                                                            });


                                                        }
                                                        else {
                                                            Log.e("Firebase", "Error getting album cover URL", albumCoverTask.getException());
                                                            // To make the ProgressBar gone
                                                            loading.setVisibility(View.GONE);
                                                        }

                                                    }
                                                });
                                            }
                                        }
                                        else {
                                            Log.e("Firebase", "Error listing albums", albumTask.getException());
                                            // To make the ProgressBar gone
                                            loading.setVisibility(View.GONE);
                                        }
                                    }
                                });

                            }

                        }
                        else {
                            Log.e("Firebase", "Error listing artists", artistTask.getException());
                            // To make the ProgressBar gone
                            loading.setVisibility(View.GONE);
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(BaseScreen.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        // To make the ProgressBar gone
                        loading.setVisibility(View.GONE);
                    }
                });

        // Data Loaded


    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frameFragment, fragment);
        fragmentTransaction.commit();
    }


    private void replaceFragment(Fragment fragment, Bundle dataBundle) {
        // Attach the data bundle to the fragment
        fragment.setArguments(dataBundle);

        FragmentManager fragmentManager = getSupportFragmentManager();
        // Begin the fragment transaction
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Replace the current fragment with the new one
        transaction.replace(R.id.frameFragment, fragment);

        // Commit the transaction
        transaction.commit();
    }
}