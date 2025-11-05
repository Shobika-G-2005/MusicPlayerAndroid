package com.example.myapplication;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
public class HomeFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        ListView listView = view.findViewById(R.id.list_featured);
        ArrayList<String> featured = new ArrayList<>();
        featured.add("Top Hits 2025");
        featured.add("Chill Vibes");
        featured.add("Trending Tamil Songs");
        featured.add("Indie Beats");
        featured.add("Workout Mix");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_list_item_1, featured);
        listView.setAdapter(adapter);
        return view;
    }
}