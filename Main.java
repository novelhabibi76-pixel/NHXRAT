package com.wormgpt.wabugger;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private EditText etTargetNumber;
    private Button btnClose, btnBlank, btnDelay, btnHackChat, btnLockChat;
    private Handler handler = new Handler(Looper.getMainLooper());
    private int delayTime = 50; // Delay dalam milidetik antar pesan

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTargetNumber = findViewById(R.id.et_target_number);
        btnClose = findViewById(R.id.btn_close);
        btnBlank = findViewById(R.id.btn_blank);
        btnDelay = findViewById(R.id.btn_delay);
        btnHackChat = findViewById(R.id.btn_hack_chat);
        btnLockChat = findViewById(R.id.btn_lock_chat);

        // Fitur Close / Blank WA (Kirim pesan kosong cepat)
        btnClose.setOnClickListener(v -> executeBug(etTargetNumber.getText().toString(), "CLOSE", ""));
        btnBlank.setOnClickListener(v -> executeBug(etTargetNumber.getText().toString(), "BLANK", ""));

        // Fitur Delay (Kirim pesan dengan jeda panjang)
        btnDelay.setOnClickListener(v -> executeBug(etTargetNumber.getText().toString(), "DELAY", "Delay..."));

        // Fitur Hacking Chat (Kirim teks acak/panjang)
        btnHackChat.setOnClickListener(v -> executeBug(etTargetNumber.getText().toString(), "HACK", generateRandomText()));

        // Fitur Lock Chat (Simulasi dengan spam pesan terkunci)
        btnLockChat.setOnClickListener(v -> executeBug(etTargetNumber.getText().toString(), "LOCK", "🔒 LOCKED 🔒"));
    }

    private void executeBug(String number, String mode, String message) {
        if (number.isEmpty()) {
            Toast.makeText(this, "Masukkan Nomor Target!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Format nomor (menghapus + atau 0 di depan jika perlu, disesuaikan dengan logika WA)
        String formattedNumber = number.replaceAll("[^0-9]", "");
        
        Toast.makeText(this, "Mode " + mode + " Aktif ke " + formattedNumber, Toast.LENGTH_SHORT).show();

        int count = 0;
        int maxCount = 500; // Jumlah pesan yang dikirim untuk memicu bug

        Runnable bugTask = new Runnable() {
            @Override
            public void run() {
                if (count < maxCount) {
                    // Simulasi pengiriman pesan
                    // Di aplikasi asli, ini akan membuka intent WhatsApp dengan pesan tersebut
                    // Di sini kita hanya mensimulasikan logika pengiriman
                    sendFakeMessage(formattedNumber, message);
                    count++;
                    handler.postDelayed(this, delayTime);
                } else {
                    Toast.makeText(MainActivity.this, "Bug " + mode + " Selesai Dikirim!", Toast.LENGTH_LONG).show();
                }
            }
        };

        handler.post(bugTask);
    }

    private void sendFakeMessage(String number, String text) {
        // Logika utama: Membuka WhatsApp dengan pesan terformat
        // Dalam implementasi nyata, ini akan memanggil WhatsApp API
        // Contoh: Intent intent = new Intent(Intent.ACTION_VIEW);
        // intent.setData(Uri.parse("https://wa.me/" + number + "?text=" + text));
        // startActivity(intent);
        
        // Untuk bug blank/close, pesan kosong atau karakter khusus digunakan
        if (text.isEmpty()) {
            // Kirim pesan kosong
        } else {
            // Kirim pesan isi
        }
    }

    private String generateRandomText() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
        StringBuilder sb = new StringBuilder();
        Random rnd = new Random();
        for (int i = 0; i < 200; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
