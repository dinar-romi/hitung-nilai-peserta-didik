package com.example.hitungnilaipesertadidik;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView; // Tambahkan import ini

public class HomeActivity extends AppCompatActivity {
    // Ubah deklarasi menjadi CardView sesuai layout terbaru
    CardView cardNilai, cardRiwayat, cardPetunjuk, cardTentang;
    Button btExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 1. Inisialisasi CardView sesuai ID di XML terbaru
        cardNilai = findViewById(R.id.cardNilai);
        cardRiwayat = findViewById(R.id.cardRiwayat);
        cardPetunjuk = findViewById(R.id.cardPetunjuk);
        cardTentang = findViewById(R.id.cardTentang);

        // Tombol Exit tetap Button
        btExit = findViewById(R.id.Exit);

        // 2. Fungsi Klik Card Nilai (Cek Nilai)
        cardNilai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HomeActivity.this, HitungNilai.class);
                startActivity(i);
            }
        });

        // 3. Fungsi Klik Card Riwayat (FITUR BARU)
        cardRiwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HomeActivity.this, ViewRiwayatActivity.class);
                startActivity(i);
            }
        });

        // 4. Fungsi Klik Card Petunjuk
        cardPetunjuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HomeActivity.this, PetunjukActivity.class);
                startActivity(i);
            }
        });

        // 5. Fungsi Klik Card Tentang
        cardTentang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HomeActivity.this, TentangActivity.class);
                startActivity(i);
            }
        });

        // 6. Fungsi Tombol Exit
        btExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }
}