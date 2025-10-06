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

import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.util.List;

public class PlaylistSongAdapter extends RecyclerView.Adapter<PlaylistSongAdapter.ItemViewHolder>{

    private Context context;
    private List<SongModel> ls;

    public PlaylistSongAdapter(Context context, List<SongModel> ls) {
        this.context = context;
        this.ls = ls;
    }
    @NonNull
    @Override
    public PlaylistSongAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater
                .from(context)
                .inflate(R.layout.playlist_song_row,parent,false);
        return new PlaylistSongAdapter.ItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistSongAdapter.ItemViewHolder holder, int position) {
        SongModel itemList = ls.get(position);

        //set all
        holder.artistName.setText(ls.get(position).getArtistName());
        holder.songName.setText(ls.get(position).getSongName());

        String imgUrl = itemList.getSongCover();
        Picasso.get().load(imgUrl).into(holder.songCoverImg);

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
        CardView playlistSongRow;
        ImageView songCoverImg, favButton;
        TextView songName, artistName;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            playlistSongRow = itemView.findViewById(R.id.playlistSongRow);
            songCoverImg = itemView.findViewById(R.id.songCoverImg);
            favButton = itemView.findViewById(R.id.favButton);
            songName = itemView.findViewById(R.id.songName);
            artistName = itemView.findViewById(R.id.artistName);
        }
    }
}
