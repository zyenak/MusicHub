package com.example.musichub;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

public class SongsHomeAdapter extends RecyclerView.Adapter<SongsHomeAdapter.ItemViewHolder> {

    private Context context;
    private List<SongModel> ls;

    public SongsHomeAdapter(Context context, List<SongModel> ls) {
        this.context = context;
        this.ls = ls;
    }

    @NonNull
    @Override
    public SongsHomeAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater
                .from(context)
                .inflate(R.layout.song_card,parent,false);
        return new SongsHomeAdapter.ItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        SongModel itemList = ls.get(position);

        String imgUrl = itemList.getSongCover();
        Picasso.get().load(imgUrl).into(holder.songCover);
        holder.songName.setText(ls.get(position).getArtistName());

        holder.songCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, PlayingMusicScreen.class);
                //send stuff to intent here
                context.startActivity(intent);
            }
        });
    }


    @Override
    public int getItemCount() {
        return ls.size();
    }


    public class ItemViewHolder extends RecyclerView.ViewHolder {
        RelativeLayout songCard;
        ImageView songCover;
        TextView songName;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            songCard = itemView.findViewById(R.id.songCard);
            songCover = itemView.findViewById(R.id.songCover);
            songName = itemView.findViewById(R.id.songName);

        }
    }
}
