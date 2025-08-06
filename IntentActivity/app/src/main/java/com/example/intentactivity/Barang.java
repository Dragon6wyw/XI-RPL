package com.example.intentactivity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Barang extends AppCompatActivity {

    TextView tvBarang, tvNamaBarang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_barang);
        
        load();
        ambilData();
    }

    public void load() {
        tvBarang = findViewById(R.id.tvBarang);
        tvNamaBarang = findViewById(R.id.tvNamaBarang);
    }

    public void ambilData() {
        String ambil = getIntent().getStringExtra("Isi");
        if (ambil != null && !ambil.isEmpty()) {
            tvBarang.setText(ambil);
            tvNamaBarang.setText(ambil);
        }
    }
}
