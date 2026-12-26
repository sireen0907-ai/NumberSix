package com.example.numbersix;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnNavAdd = findViewById(R.id.btnNavAdd);
        Button btnNavWardrobe = findViewById(R.id.btnNavWardrobe);

        // فتح شاشة الخزانة تلقائياً عند تشغيل التطبيق
        if (savedInstanceState == null) {
            showFragment(new WardrobeFragment());
        }

        // زر الانتقال لشاشة الإضافة
        btnNavAdd.setOnClickListener(v -> showFragment(new AddOutfitFragment()));

        // زر الانتقال لشاشة الخزانة
        btnNavWardrobe.setOnClickListener(v -> showFragment(new WardrobeFragment()));
    }

    private void showFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
