package com.example.hitungnilaipesertadidik;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class TentangActivity extends AppCompatActivity {
    Button btBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang);

        // Pastikan ID ini sama dengan di XML: btBackTentang
        btBack = findViewById(R.id.btBackTentang);

        btBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Kembali ke HomeActivity
            }
        });
    }
}