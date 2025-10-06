package com.example.musichub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SongSearchAdapter extends RecyclerView.Adapter<SongSearchAdapter.ItemViewHolder>{
    private Context context;
    private List<SongModel> ls;

    public SongSearchAdapter(Context context, List<SongModel> ls) {
        this.context = context;
        this.ls = ls;
    }
    @NonNull
    @Override
    public SongSearchAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater
                .from(context)
                .inflate(R.layout.song_row,parent,false);
        return new SongSearchAdapter.ItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull SongSearchAdapter.ItemViewHolder holder, int position) {

        SongModel itemList = ls.get(position);

        //set all
        holder.songName.setText(ls.get(position).getArtistName());

        holder.favButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }

    @Override
    public int getItemCount() {
        return ls.size();
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        LinearLayout songRow;;
        ImageView songCoverImg, favButton;
        TextView songName, artistName;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            songRow = itemView.findViewById(R.id.songRow);
            songCoverImg = itemView.findViewById(R.id.songCoverImg);
            favButton = itemView.findViewById(R.id.favButton);
            songName = itemView.findViewById(R.id.songName);
            artistName = itemView.findViewById(R.id.artistName);
        }
    }
}
