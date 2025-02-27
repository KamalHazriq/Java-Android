package com.example.mycafeapp_a189646;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnMinus, btnCheckOut;
    TextView tvQuantity;
    EditText etName;
    int quantity;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = findViewById(R. id.btn_add);
        btnMinus = findViewById(R. id.btn_minus);
        btnCheckOut = findViewById(R. id.btn_check_out);
        tvQuantity = findViewById(R. id.tv_quantity);
        etName = findViewById(R. id.et_name);

        quantity = 1;

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity++;
                tvQuantity.setText(""+quantity);
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity--;
                tvQuantity.setText(""+quantity);
            }
        });

        btnCheckOut.setOnClickListener(new View.OnClickListener() {
            String name;

            @Override
            public void onClick(View view) {
                name= etName.getText().toString();
                Toast.makeText(MainActivity.this,"Thank you " + name + " for ordering: " + quantity + " Latte!",Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, OrderDetailsActivity.class);
            intent.putExtra("quantity",quantity);
            intent.putExtra("name",name);
            startActivity(intent);
            }
        });
    }
}