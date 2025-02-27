package com.example.myrecyclerview_a189646;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class VBshoeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vbshoe_detail);

        Intent intent = getIntent();

        TextView tvName = findViewById(R.id.tv_vbshoe_name_detail);
        tvName.setText(intent.getStringExtra("VBshoeName"));

    }
}