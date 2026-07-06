package com.kelompok4.psikotesderetangka;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.kelompok4.psikotesderetangka.R;

public class MainActivity extends AppCompatActivity {

    // Inisialisasi komponen UI
    private TextView tvInfo, tvSoal, tvStatus;
    private EditText etJawaban;
    private Button btnCek;

    // Data Soal (Deret Angka dan Kunci Jawaban)
    private String[] daftarSoal = {
            "2, 4, 6, 8, ...",       // Pola +2
            "5, 10, 15, 20, ...",    // Pola +5
            "1, 2, 4, 8, ...",       // Pola x2
            "3, 6, 9, 12, ...",      // Pola +3
            "10, 20, 30, 40, ...",   // Pola +10
            "100, 90, 80, 70, ...",  // Pola -10
            "2, 5, 8, 11, ...",      // Pola +3
            "1, 3, 9, 27, ...",      // Pola x3
            "50, 45, 40, 35, ...",   // Pola -5
            "1, 4, 9, 16, ...",      // Pola Kuadrat
            "2, 4, 8, 14, 22, ...",  // Pola bertingkat (+2, +4, +6, +8, +10)
            "1, 1, 2, 3, 5, 8, ...", // Fibonacci
            "80, 40, 20, 10, ...",   // Pola :2
            "3, 4, 7, 11, 18, ...",  // Pola penjumlahan 2 angka sebelumnya
            "1, 8, 27, 64, ...",     // Pola Pangkat 3
            "2, 6, 18, 54, ...",     // Pola x3
            "100, 95, 85, 70, ...",  // Pola pengurangan bertingkat (-5, -10, -15...)
            "1, 4, 7, 10, ...",      // Pola +3
            "1, 2, 6, 24, ...",      // Pola perkalian bertingkat (x1, x2, x3, x4...)
            "20, 19, 17, 14, ...",   // Pola pengurangan bertahap (-1, -2, -3...)
            "5, 7, 11, 17, ...",     // Pola +2, +4, +6, +8
            "2, 3, 5, 7, 11, ...",   // Bilangan Prima
            "1, 2, 6, 12, 36, ...",  // Pola x2, x3, x2, x3
            "4, 9, 16, 25, 36, ...", // Bilangan Kuadrat
            "100, 50, 48, 24, 22, ...", // Pola :2, -2, :2, -2
            "1, 4, 2, 8, 4, 16, ...", // Pola x4, :2, x4, :2
            "3, 8, 15, 24, 35, ...", // Pola n^2 - 1
            "2, 4, 12, 48, ...",     // Pola x2, x3, x4, x5
            "1, 3, 6, 10, 15, ...",  // Bilangan Segitiga (+2, +3, +4, +5)
            "10, 12, 15, 19, 24, ..." // Pola +2, +3, +4, +5
    };

    private int[] kunciJawaban = {10, 25, 16, 15, 50, 60, 14, 81, 30, 25, 32, 13, 5, 29, 125, 162, 50, 13, 120, 10, 25, 13, 72, 49, 11, 8, 48, 240, 21, 30};

    private int indeksSoalSekarang = 0;
    private int skor = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Menghubungkan komponen di XML dengan variabel Java
        tvInfo = findViewById(R.id.tv_info);
        tvSoal = findViewById(R.id.tv_soal);
        tvStatus = findViewById(R.id.tv_status);
        etJawaban = findViewById(R.id.et_jawaban);
        btnCek = findViewById(R.id.btn_cek);

        // Tampilkan soal pertama saat aplikasi dibuka
        tampilkanSoal();

        // Logika ketika tombol Cek Jawaban diklik
        btnCek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesJawaban();
            }
        });
    }

    private void tampilkanSoal() {
        if (indeksSoalSekarang < daftarSoal.length) {
            // Perbarui teks info nomor soal dan skor
            tvInfo.setText("Soal: " + (indeksSoalSekarang + 1) + "/" + daftarSoal.length + " | Skor: " + skor);
            // Tampilkan deret angka
            tvSoal.setText(daftarSoal[indeksSoalSekarang]);
            // Kosongkan input jawaban dari soal sebelumnya
            etJawaban.setText("");
            tvStatus.setText("");
            btnCek.setText("Cek Jawaban");
        } else {
            // Jika semua soal sudah selesai dikerjakan
            tvInfo.setText("Selesai!");
            tvSoal.setText("Skor Akhir Anda: " + skor);
            etJawaban.setVisibility(View.GONE); // Sembunyikan input
            btnCek.setText("Main Lagi");
            tvStatus.setText("Kerja bagus!");
            tvStatus.setTextColor(getResources().getColor(android.R.color.white));
        }
    }

    private void prosesJawaban() {
        // Jika tombol berfungsi sebagai "Main Lagi" setelah game selesai
        if (indeksSoalSekarang >= daftarSoal.length) {
            indeksSoalSekarang = 0;
            skor = 0;
            etJawaban.setVisibility(View.VISIBLE);
            tampilkanSoal();
            return;
        }

        // Ambil input dari pengguna
        String inputUser = etJawaban.getText().toString().trim();

        // Validasi jika input kosong
        if (inputUser.isEmpty()) {
            Toast.makeText(this, "Silakan masukkan jawaban terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Konversi jawaban ke angka
        int jawabanUser = Integer.parseInt(inputUser);

        // Cek apakah jawaban benar
        if (jawabanUser == kunciJawaban[indeksSoalSekarang]) {
            skor += 10; // Tambah skor jika benar
            tvStatus.setText("BENAR!");
            tvStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            tvStatus.setText("SALAH! (Jawaban: " + kunciJawaban[indeksSoalSekarang] + ")");
            tvStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }

        // Tunggu sebentar atau biarkan user klik tombol untuk lanjut ke soal berikutnya
        indeksSoalSekarang++;

        // Mengubah teks tombol agar alurnya jelas (User bisa melihat jawabannya dulu sebelum lanjut)
        btnCek.setText("Soal Berikutnya");
        btnCek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tampilkanSoal();
                // Kembalikan listener tombol ke fungsi awal untuk mengecek jawaban
                btnCek.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prosesJawaban();
                    }
                });
            }
        });
    }
}