package com.example.hitungnilaipesertadidik;

import android.content.SharedPreferences; // Untuk fitur simpan riwayat
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HitungNilai extends AppCompatActivity {
    // Penambahan variabel btHome sesuai update XML terbaru
    EditText edTugas, edKehadiran, edNilaiAngka, edUTS, edUAS, edHuruf, edNama, edStatus;
    Button btHitung, btReset, btHome;
    String vhuruf;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hitung_nilai);

        // Inisialisasi komponen
        edNama = findViewById(R.id.edNama);
        edTugas = findViewById(R.id.edTugas);
        edKehadiran = findViewById(R.id.edKehadiran);
        edUTS = findViewById(R.id.edUTS);
        edUAS = findViewById(R.id.edUAS);
        edNilaiAngka = findViewById(R.id.edNilaiAngka);
        edHuruf = findViewById(R.id.edHuruf);
        edStatus = findViewById(R.id.edStatus);
        btHitung = findViewById(R.id.btHitung);
        btReset = findViewById(R.id.btReset);
        btHome = findViewById(R.id.btHome); // Inisialisasi tombol home baru

        // 1. Fungsi Tombol Hitung & Simpan Riwayat
        btHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String sNama = edNama.getText().toString();
                    String sTugas = edTugas.getText().toString();
                    String sHadir = edKehadiran.getText().toString();
                    String sUTS = edUTS.getText().toString();
                    String sUAS = edUAS.getText().toString();

                    // Validasi: Input tidak boleh kosong
                    if (sNama.isEmpty() || sTugas.isEmpty() || sHadir.isEmpty() || sUTS.isEmpty() || sUAS.isEmpty()) {
                        Toast.makeText(HitungNilai.this, "Mohon isi semua data!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    float tugas = Float.parseFloat(sTugas);
                    float kehadiran = Float.parseFloat(sHadir);
                    float uts = Float.parseFloat(sUTS);
                    float uas = Float.parseFloat(sUAS);

                    // Validasi: Angka harus antara 0 - 100
                    if (tugas > 100 || kehadiran > 100 || uts > 100 || uas > 100 ||
                            tugas < 0 || kehadiran < 0 || uts < 0 || uas < 0) {
                        Toast.makeText(HitungNilai.this, "Nilai tidak valid (0-100)!", Toast.LENGTH_LONG).show();
                        return;
                    }

                    // Perhitungan Nilai Akhir
                    double nilai_angka = (0.1 * kehadiran) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);

                    // Logika Nilai Huruf
                    if (nilai_angka >= 80) { vhuruf = "A"; }
                    else if (nilai_angka >= 70) { vhuruf = "B"; }
                    else if (nilai_angka >= 60) { vhuruf = "C"; }
                    else { vhuruf = "D"; }

                    // Logika Status Kelulusan
                    String vStatus;
                    if (nilai_angka >= 70) {
                        vStatus = "LULUS";
                        edStatus.setTextColor(Color.BLUE);
                    } else {
                        vStatus = "TIDAK LULUS";
                        edStatus.setTextColor(Color.RED);
                    }

                    // Tampilkan Hasil ke Layar
                    edStatus.setText(vStatus);
                    edNilaiAngka.setText(String.format("%.2f", nilai_angka));
                    edHuruf.setText(vhuruf);

                    // --- FITUR SIMPAN OTOMATIS KE RIWAYAT ---
                    SharedPreferences pref = getSharedPreferences("DataNilai", MODE_PRIVATE);
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putString("nama_terakhir", sNama);
                    editor.putString("nilai_terakhir", String.format("%.2f", nilai_angka));
                    editor.putString("status_terakhir", vStatus);
                    editor.apply();

                    Toast.makeText(HitungNilai.this, "Hasil berhasil dihitung & disimpan!", Toast.LENGTH_SHORT).show();

                } catch (Exception e) {
                    Toast.makeText(HitungNilai.this, "Terjadi kesalahan input!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 2. Fungsi Tombol Reset
        btReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edNama.setText("");
                edKehadiran.setText("");
                edTugas.setText("");
                edUTS.setText("");
                edUAS.setText("");
                edNilaiAngka.setText("");
                edHuruf.setText("");
                edStatus.setText("");
                edNama.requestFocus();
            }
        });

        // 3. Fungsi Tombol Kembali ke Home
        if (btHome != null) {
            btHome.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish(); // Kembali ke halaman utama
                }
            });
        }
    }
}