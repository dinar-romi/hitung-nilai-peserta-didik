package com.example.hitungnilaipesertadidik;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ViewRiwayatActivity extends AppCompatActivity {
    TextView tvNama, tvNilai, tvStatus;
    Button btBack, btHapus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_riwayat);

        // Inisialisasi sesuai ID di XML
        tvNama = findViewById(R.id.tvViewNama);
        tvNilai = findViewById(R.id.tvViewNilai);
        tvStatus = findViewById(R.id.tvViewStatus);
        btBack = findViewById(R.id.btBackView);
        btHapus = findViewById(R.id.btHapusRiwayat);

        // Memanggil data yang tersimpan
        SharedPreferences pref = getSharedPreferences("DataNilai", MODE_PRIVATE);
        tvNama.setText("Nama: " + pref.getString("nama_terakhir", "-"));
        tvNilai.setText("Nilai Akhir: " + pref.getString("nilai_terakhir", "0.0"));
        tvStatus.setText("STATUS: " + pref.getString("status_terakhir", "-"));

        // Fungsi Tombol Hapus
        btHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = pref.edit();
                editor.clear(); // Menghapus seluruh riwayat simpanan
                editor.apply();

                // Reset tampilan teks
                tvNama.setText("Nama: -");
                tvNilai.setText("Nilai Akhir: 0.0");
                tvStatus.setText("STATUS: -");

                Toast.makeText(ViewRiwayatActivity.this, "Riwayat berhasil dihapus!", Toast.LENGTH_SHORT).show();
            }
        });

        btBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}