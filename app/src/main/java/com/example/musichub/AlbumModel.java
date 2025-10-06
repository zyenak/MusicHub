package com.example.musichub;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class AlbumModel implements Parcelable {
    String albumName, artistName, albumCover;
    int songCount;
    ArrayList<SongModel> albumSongs;

    public AlbumModel(){};
    public AlbumModel(String albumName, String artistName, String albumCover, int songCount, ArrayList<SongModel> albumSongs) {
        this.albumName = albumName;
        this.artistName = artistName;
        this.albumCover = albumCover;
        this.songCount = songCount;
        this.albumSongs = albumSongs;
    }
    public AlbumModel(String albumName, String artistName, String albumCover) {
        this.albumName = albumName;
        this.artistName = artistName;
        this.albumCover = albumCover;
    }
<<<<<<< Updated upstream
=======

    protected AlbumModel(Parcel in) {
        albumName = in.readString();
        artistName = in.readString();
        albumCover = in.readString();
        songCount = in.readInt();
    }

    public static final Creator<AlbumModel> CREATOR = new Creator<AlbumModel>() {
        @Override
        public AlbumModel createFromParcel(Parcel in) {
            return new AlbumModel(in);
        }

        @Override
        public AlbumModel[] newArray(int size) {
            return new AlbumModel[size];
        }
    };
>>>>>>> Stashed changes

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getAlbumCover() {
        return albumCover;
    }

    public void setAlbumCover(String albumCover) {
        this.albumCover = albumCover;
    }

    public int getSongCount() {
        return songCount;
    }

    public void setSongCount(int songCount) {
        this.songCount = songCount;
    }

    public ArrayList<SongModel> getAlbumSongs() {
        return albumSongs;
    }

    public void setAlbumSongs(ArrayList<SongModel> albumSongs) {
        this.albumSongs = albumSongs;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(albumName);
        dest.writeString(artistName);
        dest.writeString(albumCover);
        dest.writeInt(songCount);
    }
}

