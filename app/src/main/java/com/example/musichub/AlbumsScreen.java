package com.example.musichub;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.List;

public class AlbumsScreen extends Fragment {
    View view;
    List<AlbumModel> albumList;
    RecyclerView albumsRV;
    AlbumAdapter albumsAdapter;
    ImageView backButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_albums_screen, container, false);

        albumList = new ArrayList<>();

        Bundle args = getArguments();
        if (args != null) {
            albumList = args.<AlbumModel>getParcelableArrayList("allAlbums");

        }


        backButton =  view.findViewById(R.id.backButton);
        albumsRV = view.findViewById(R.id.albumRecyclerView);

        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getContext(), 2);
        albumsRV.setLayoutManager(layoutManager);
        // Set padding to reduce the gap
        int padding = getResources().getDimensionPixelSize(R.dimen.albums_rv_vertical_padding);
        albumsRV.setPadding(0, 0, 0, padding);
        albumsRV.setClipToPadding(false);


        // Update RecyclerView adapter
        albumsAdapter = new AlbumAdapter(getContext(), albumList);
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