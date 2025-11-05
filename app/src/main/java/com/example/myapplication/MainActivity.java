package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        DatabaseHelper db = new DatabaseHelper(this);

        // Insert only if empty
        if (db.getAllSongs().getCount() == 0) {
            db.insertSong("Song 1", "Unknown Artist", "android.resource://" + getPackageName() + "/" + R.raw.song1);
            db.insertSong("Song 2", "Unknown Artist", "android.resource://" + getPackageName() + "/" + R.raw.song2);
            db.insertSong("Song 3", "Unknown Artist", "android.resource://" + getPackageName() + "/" + R.raw.song3);
        }
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);
        // Default fragment
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new HomeFragment())
                .commit();
    }

    private final BottomNavigationView.OnItemSelectedListener navListener =
            new BottomNavigationView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment selected = null;
                    int id = item.getItemId();

                    if (id == R.id.nav_home) {
                        selected = new HomeFragment();
                    } else if (id == R.id.nav_library) {
                        selected = new LibraryFragment();
                    } else if (id == R.id.nav_player) {
                        selected = new PlayerFragment();
                    } else if (id == R.id.nav_search) {
                        selected = new SearchFragment();
                    }

                    if (selected != null) {
                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.fragment_container, selected)
                                .commit();
                    }
                    return true;
                }
            };
}
