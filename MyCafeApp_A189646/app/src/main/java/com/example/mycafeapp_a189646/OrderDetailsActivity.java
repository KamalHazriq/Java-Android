package com.example.mycafeapp_a189646;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.net.URI;


public class OrderDetailsActivity extends AppCompatActivity implements View.OnClickListener  {

    ImageButton imgBtnCall,imgBtnWeb, imgBtnEmail,imgBtnVid, imgBtnLoc;
    TextView tvName, tvQuantity;
    String name;
    int quantity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        imgBtnCall = findViewById(R.id.img_btn_call_order_act);
        imgBtnWeb = findViewById(R.id.img_btn_web_order_act);
        imgBtnEmail = findViewById(R.id.img_btn_email_order_act);
        imgBtnVid = findViewById(R.id.img_btn_vid_order_act);
        imgBtnLoc = findViewById(R.id.img_btn_loc_order_act);

        tvName = findViewById(R.id.tv_name_order_act);
        tvQuantity = findViewById(R.id.tv_quantity_order_act);

        Intent intent = getIntent();
        quantity = intent.getIntExtra("quantity",0 );
        name = intent.getStringExtra("name");

        tvName.setText(name);
        tvQuantity.setText(""+quantity);

        imgBtnCall.setOnClickListener(this);
        imgBtnWeb.setOnClickListener(this);
        imgBtnEmail.setOnClickListener(this);
        imgBtnVid.setOnClickListener(this);
        imgBtnLoc.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.img_btn_call_order_act:

                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel: 0192634050"));

                if(callIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(callIntent);
                }
                else{
                    Toast.makeText(OrderDetailsActivity.this,"Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
                }

                break;

            case R.id.img_btn_web_order_act:
                Uri webpage = Uri.parse("http://www.google.com");
                Intent webIntent = new Intent(Intent.ACTION_VIEW, webpage);

                if(webIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(webIntent);
                } else {
                    Toast.makeText(OrderDetailsActivity.this,"Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
                }
                break;

            case R.id.img_btn_email_order_act:
                Intent emailIntent =new Intent(Intent.ACTION_SEND);
                emailIntent.setType("text/plain");
                emailIntent.putExtra(Intent.EXTRA_SUBJECT,"Your order from My Cafe App");
                emailIntent.putExtra(Intent.EXTRA_TEXT,"Email message: Information about your order.");
                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"MyCafeA189646@gmail.com"});

                if(emailIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(emailIntent);
                }
                else{
                    Toast.makeText(OrderDetailsActivity.this,"Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
                }

                break;

            case R.id.img_btn_vid_order_act:

                Uri ytpage = Uri.parse("https://www.youtube.com/watch?v=0R2kYVRxcYU&ab_channel=ZUSCoffee%C2%AE");
                Intent ytIntent = new Intent(Intent.ACTION_VIEW, ytpage);
                ytIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ytIntent.setPackage("com.google.android.youtube");
                if(ytIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(ytIntent);
                } else {
                    Toast.makeText(OrderDetailsActivity.this,"Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
                }
                
                break;

            case R.id.img_btn_loc_order_act:
                Uri location = Uri.parse("geo:0,0?q=Zus+Coffee+Gombak");
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
                mapIntent.setPackage("com.google.android.apps.maps"); // Specify the Google Maps package.

                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                } else {
                    Toast.makeText(this, "Sorry, no app can handle this action", Toast.LENGTH_SHORT).show();
                }
                break;

        }
    }
}


