package com.example.musichub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.ItemViewHolder> {

    private Context context;
    private List<AlbumModel> ls;

    public AlbumAdapter(Context context, List<AlbumModel> ls) {
        this.context = context;
        this.ls = ls;
    }


    @NonNull
    @Override
    public AlbumAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater
                .from(context)
                .inflate(R.layout.album_card,parent,false);
        return new ItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        AlbumModel itemList = ls.get(position);
        ArrayList<SongModel> songs = new ArrayList<>();
        songs = itemList.getAlbumSongs();

        //set all
        holder.singerName.setText(ls.get(position).getArtistName());
        holder.albumSongCount.setText(ls.get(position).getSongCount() + " Tracks");
        String imgUrl = itemList.getAlbumCover();
        Picasso.get().load(imgUrl).into(holder.albumCover);

        holder.albumCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Pass the selected album data to the fragment using arguments
                Bundle dataBundle = new Bundle();
                dataBundle.putParcelable("selectedAlbum", itemList);
                AlbumSingleScreen fragment = new AlbumSingleScreen();
                fragment.setArguments(dataBundle);


                FragmentTransaction transaction =((AppCompatActivity) context).getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.frameFragment, fragment);
                transaction.addToBackStack(null);
                transaction.commit();

            }
        });
    }

    @Override
    public int getItemCount() {
        return ls.size();
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        CardView albumCard;
        ImageView albumCover;
        TextView singerName, albumSongCount;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            albumCard = itemView.findViewById(R.id.albumCard);
            albumCover = itemView.findViewById(R.id.albumCover);
            singerName = itemView.findViewById(R.id.singerName);
            albumSongCount = itemView.findViewById(R.id.albumSongCount);

        }
    }
}
