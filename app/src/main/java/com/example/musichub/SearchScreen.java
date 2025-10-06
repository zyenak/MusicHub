package com.example.musichub;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.ArrayList;


public class SearchScreen extends Fragment {

    View view;
    ImageView searchIcon;
    ArrayList<AlbumModel> albums = new ArrayList<>();
    ArrayList<SongModel> allSongs = new ArrayList<>();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_search_screen, container, false);

        //get allsongs and all albums from intent if passed
        Bundle args = getArguments();
        if (args != null) {
            albums = args.<AlbumModel>getParcelableArrayList("allAlbums");
            allSongs = args.<SongModel>getParcelableArrayList("allSongs");
        }

        searchIcon = view.findViewById(R.id.searchIcon);

        searchIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                replaceFragment(new SearchResultsScreen());

            }
        });


        return view;
    }

    private void replaceFragment(Fragment fragment) {
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.frameFragment, fragment);
        transaction.addToBackStack(null); // Add to back stack for back navigation
        transaction.commit();
    }
}