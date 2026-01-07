package com.example.hitungnilaipesertadidik;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PetunjukActivity extends AppCompatActivity {
    Button btBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petunjuk);

        // Inisialisasi tombol kembali sesuai ID di XML
        btBack = findViewById(R.id.btBack);

        btBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Menutup activity ini untuk kembali ke HomeActivity
                finish();
            }
        });
    }
}