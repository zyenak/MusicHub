package com.example.musichub;

<<<<<<< Updated upstream
public class SongModel {
    String songName, artistName, songCover, songUrl;

=======
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class SongModel implements Parcelable {
    String songName, artistName, songCover, songUrl;
    boolean playlist; //if in users playlist = 1 else 0
>>>>>>> Stashed changes


    public SongModel(){};
    public SongModel(String songName, String artistName, String songCover, String songUrl) {
        this.songName = songName;
        this.artistName = artistName;
        this.songCover = songCover;
        this.songUrl = songUrl;
    }

    public SongModel(String songName, String artistName, String songCover) {
        this.songName = songName;
        this.artistName = artistName;
        this.songCover = songCover;
    }

<<<<<<< Updated upstream
=======
    protected SongModel(Parcel in) {
        songName = in.readString();
        artistName = in.readString();
        songCover = in.readString();
        songUrl = in.readString();
    }

    public boolean isPlaylist() {
        return playlist;
    }

    public void setPlaylist(boolean playlist) {
        this.playlist = playlist;
    }

    public static final Creator<SongModel> CREATOR = new Creator<SongModel>() {
        @Override
        public SongModel createFromParcel(Parcel in) {
            return new SongModel(in);
        }

        @Override
        public SongModel[] newArray(int size) {
            return new SongModel[size];
        }
    };

>>>>>>> Stashed changes
    public String getSongUrl() {
        return songUrl;
    }

    public void setSongUrl(String songUrl) {
        this.songUrl = songUrl;
    }
    public String getSongName() {
        return songName;
    }

    public void setSongName(String songName) {
        this.songName = songName;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getSongCover() {
        return songCover;
    }

    public void setSongCover(String songCover) {
        this.songCover = songCover;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(songName);
        dest.writeString(artistName);
        dest.writeString(songCover);
        dest.writeString(songUrl);
    }
}
