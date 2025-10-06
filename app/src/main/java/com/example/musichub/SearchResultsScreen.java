package com.example.musichub;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.ArrayList;

public class SearchResultsScreen extends Fragment {

    View view;
    ImageView backButton;
    RecyclerView resultsRV;
    ArrayList<SongModel> songList;
    SongSearchAdapter songAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_search_results_screen, container, false);

        backButton = view.findViewById(R.id.backButton);
        resultsRV = view.findViewById(R.id.resultsRecyclerView);
        songList = new ArrayList<>();

        LinearLayoutManager layoutManager2 = new LinearLayoutManager(getContext());
        layoutManager2.setOrientation(RecyclerView.VERTICAL);
        resultsRV.setLayoutManager(layoutManager2);

        songAdapter = new SongSearchAdapter(getContext(), songList);
        resultsRV.setAdapter(songAdapter);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                FragmentManager fragmentManager = getParentFragmentManager();
                if (fragmentManager.getBackStackEntryCount() > 0) {
                    fragmentManager.popBackStack();
                } else {
                    // If there is no fragment in the back stack, finish the activity.
                    getActivity().finish();
                }
            }
        });

        return view;
    }
}