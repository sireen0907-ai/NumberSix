package com.example.numbersix;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;

public class WardrobeFragment extends Fragment {

    private RecyclerView rvWardrobe;
    private OutfitAdapter adapter;
    private ArrayList<Outfit> outfitList;

    public WardrobeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_wardrobe, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvWardrobe = view.findViewById(R.id.rvWardrobe);
        rvWardrobe.setLayoutManager(new LinearLayoutManager(getContext()));

        outfitList = new ArrayList<>();
        adapter = new OutfitAdapter(getContext(), outfitList);
        rvWardrobe.setAdapter(adapter);

        loadWardrobeItems();
    }

    private void loadWardrobeItems() {
        Firebase.getInstance().getDb()
                .collection("wardrobe")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    outfitList.clear();
                    for (DocumentSnapshot doc : queryDocumentSnapshots) {
                        Outfit outfit = doc.toObject(Outfit.class);
                        if (outfit != null) {
                            outfitList.add(outfit);
                        }
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Failed to load items: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
