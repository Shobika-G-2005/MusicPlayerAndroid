package com.example.myapplication;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import android.database.Cursor;
import java.util.ArrayList;

public class PlayerFragment extends Fragment {

    private MediaPlayer mediaPlayer;
    private ImageButton playBtn, nextBtn, prevBtn;
    private TextView songTitle;
    private int currentSongIndex = 0;

    DatabaseHelper db;
    ArrayList<String> songPaths;
    ArrayList<String> songNames;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_player, container, false);

        songTitle = view.findViewById(R.id.song_title);
        playBtn = view.findViewById(R.id.play_button);
        nextBtn = view.findViewById(R.id.next_button);
        prevBtn = view.findViewById(R.id.prev_button);

        db = new DatabaseHelper(getContext());
        songPaths = new ArrayList<>();
        songNames = new ArrayList<>();

        // ✅ Load songs from SQLite
        Cursor cursor = db.getAllSongs();
        if (cursor.moveToFirst()) {
            do {
                songNames.add(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TITLE)));
                songPaths.add(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PATH)));
            } while (cursor.moveToNext());
        }
        cursor.close();

        if (songPaths.isEmpty()) {
            songTitle.setText("No songs found in database");
            return view;
        }

        // Initialize MediaPlayer with first song
        songTitle.setText(songNames.get(currentSongIndex));
        mediaPlayer = MediaPlayer.create(getContext(), Uri.parse(songPaths.get(currentSongIndex)));

        // ▶️ Play/Pause
        playBtn.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                playBtn.setImageResource(R.drawable.ic_play);
            } else {
                mediaPlayer.start();
                playBtn.setImageResource(R.drawable.ic_pause);
            }
        });

        // ⏭ Next
        nextBtn.setOnClickListener(v -> changeSong(1));

        // ⏮ Previous
        prevBtn.setOnClickListener(v -> changeSong(-1));

        return view;
    }

    private void changeSong(int direction) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }

        currentSongIndex += direction;
        if (currentSongIndex >= songPaths.size()) currentSongIndex = 0;
        if (currentSongIndex < 0) currentSongIndex = songPaths.size() - 1;

        songTitle.setText(songNames.get(currentSongIndex));
        mediaPlayer = MediaPlayer.create(getContext(), Uri.parse(songPaths.get(currentSongIndex)));
        mediaPlayer.start();
        playBtn.setImageResource(R.drawable.ic_pause);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
