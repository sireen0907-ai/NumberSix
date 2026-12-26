package com.example.numbersix;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.storage.StorageReference;

public class AddOutfitFragment extends Fragment {

    private ImageView ivOutfitPhoto;
    private EditText etOutfitName, etOutfitCategory, etOutfitColor, etOutfitStore;
    private Button btnAddOutfit;
    private Uri selectedImageUri;

    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    ivOutfitPhoto.setImageURI(uri);
                }
            });

    public AddOutfitFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_outfit, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ivOutfitPhoto = view.findViewById(R.id.ivOutfitPhoto);
        etOutfitName = view.findViewById(R.id.etOutfitName);
        etOutfitCategory = view.findViewById(R.id.etOutfitCategory);
        etOutfitColor = view.findViewById(R.id.etOutfitColor);
        etOutfitStore = view.findViewById(R.id.etOutfitStore);
        btnAddOutfit = view.findViewById(R.id.btnAddOutfit);

        ivOutfitPhoto.setOnClickListener(v -> pickImageLauncher.launch("image/*"));
        btnAddOutfit.setOnClickListener(v -> addOutfitToFirebase());
    }

    private void addOutfitToFirebase() {
        String name = etOutfitName.getText().toString().trim();
        String category = etOutfitCategory.getText().toString().trim();
        String color = etOutfitColor.getText().toString().trim();
        String store = etOutfitStore.getText().toString().trim();

        if (selectedImageUri == null || name.isEmpty() || category.isEmpty() || color.isEmpty()) {
            Toast.makeText(getContext(), "Please select a photo and fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        btnAddOutfit.setEnabled(false);

        DocumentReference docRef = Firebase.getInstance().getDb().collection("wardrobe").document();
        String id = docRef.getId();

        StorageReference storageRef = Firebase.getInstance().getStorage().getReference().child("outfits/" + id + ".jpg");

        storageRef.putFile(selectedImageUri)
                .addOnSuccessListener(taskSnapshot -> {
                    storageRef.getDownloadUrl().addOnSuccessListener(downloadUri -> {
                        String imageUrl = downloadUri.toString();
                        Outfit outfit = new Outfit(id, name, color, category, store, imageUrl);

                        docRef.set(outfit)
                                .addOnSuccessListener(aVoid -> {
                                    Toast.makeText(getContext(), "Item added to wardrobe!", Toast.LENGTH_SHORT).show();
                                    btnAddOutfit.setEnabled(true);
                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                    btnAddOutfit.setEnabled(true);
                                });
                    });
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    btnAddOutfit.setEnabled(true);
                });
    }
}
