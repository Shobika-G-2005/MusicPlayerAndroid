package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public class SearchFragment extends Fragment {

    EditText searchInput;
    ListView resultList;
    ArrayList<String> allSongs;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        searchInput = view.findViewById(R.id.search_input);
        resultList = view.findViewById(R.id.search_list);

        allSongs = new ArrayList<>();
        allSongs.add("Perfect – Ed Sheeran");
        allSongs.add("Believer – Imagine Dragons");
        allSongs.add("Shape of You – Ed Sheeran");
        allSongs.add("Vaathi Coming – Anirudh");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_list_item_1, allSongs);
        resultList.setAdapter(adapter);

        return view;
    }
}
