package com.example.mysp_a189646;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private static final float DEFAULT_TEXT_SIZE_SP = 24.0f;

    TextView tv_language,tv_sound,tv_size,tv_1,tv_2,tv_3,tv_4;
    LinearLayout ll_setting_language,ll_setting_notification,ll_setting_sound,ll_setting_size;
    Switch switch_notification;
    Button btn_reset;

    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;
    String SP_LANGUAGE = "language";
    String SP_NOTIFICATION = "notification";
    String SP_SOUND = "sound";
    String SP_SIZE = "size";

    String[] sizes = {"Small","Medium","Large"};
    String[] sounds = {"Aurora","Bamboo","Chord","Hello","Input","Keys","Popcorn","Pulse","Synth","Tri-tone","Xylophone"};
    String[] values = {"English","Malay","Chinese","Tamil","Spanish"};
    AlertDialog alertDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv_language = findViewById(R.id.tv_language);
        tv_sound = findViewById(R.id.tv_sound);
        switch_notification = findViewById(R.id.switch_notification);
        ll_setting_language = findViewById(R.id.ll_setting_language);
        ll_setting_notification = findViewById(R.id.ll_setting_notification);
        ll_setting_sound = findViewById(R.id.ll_setting_sound);
        btn_reset = findViewById(R.id.btn_reset);
        ll_setting_size = findViewById(R.id.ll_setting_size);
        tv_size = findViewById(R.id.tv_size);
        tv_1 = findViewById(R.id.tv_1);
        tv_2 = findViewById(R.id.tv_2);
        tv_3 = findViewById(R.id.tv_3);
        tv_4 = findViewById(R.id.tv_4);

        sharedPref = getSharedPreferences("app_settings", MODE_PRIVATE);
        editor = sharedPref.edit();

        switch_notification.setChecked(sharedPref.getBoolean(SP_NOTIFICATION,false));
        tv_language.setText(values[sharedPref.getInt(SP_LANGUAGE,0)]);
        tv_sound.setText(sounds[sharedPref.getInt(SP_SOUND,0)]);
        tv_size.setText(sizes[sharedPref.getInt(SP_SIZE,0)]);
        updateTextSizes(sharedPref.getInt(SP_SIZE,0));

        switch_notification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean b) {
                editor.putBoolean(SP_NOTIFICATION, b);
                editor.commit();
            }
        });

        ll_setting_notification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Boolean switchState = switch_notification.isChecked();
                switch_notification.setChecked(!switchState);
                editor.putBoolean(SP_NOTIFICATION, !switchState);
                editor.commit();

            }
        });

        ll_setting_language.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowLanguageOptions();
            }
        });

        ll_setting_sound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowSoundOptions();
            }
        });

        ll_setting_size.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ShowSizeOptions();
            }
        });

        btn_reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetSettings(view);
            }
        });

    }

    public void ShowSizeOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Select your Font Size");
        builder.setSingleChoiceItems(sizes, sharedPref.getInt(SP_SIZE,0), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                editor.putInt(SP_SIZE, i);
                editor.commit();

                alertDialog.dismiss();
                tv_size.setText(sizes[sharedPref.getInt(SP_SIZE,0)]);

                updateTextSizes(i);
            }
        });

        alertDialog = builder.create();
        alertDialog.show();
    }

    private void updateTextSizes(int i) {

        float fsize;
        switch (i) {
            case 0:
                fsize = 16.0f;
                editor.putInt(SP_SIZE,0);
                editor.commit();
                break;

            case 1:
                fsize = 24.0f;
                editor.putInt(SP_SIZE,1);
                editor.commit();
                break;

            case 2:
                fsize = 32.0f;
                editor.putInt(SP_SIZE,2);
                editor.commit();
                break;

            default:
                fsize = 24.0f; // Default size if none of the cases match
                break;

        }

        tv_size.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_language.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_sound.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_1.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_2.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_3.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);
        tv_4.setTextSize(TypedValue.COMPLEX_UNIT_SP,fsize);

    }

    public void ShowSoundOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Select your Notification Sound");
        builder.setSingleChoiceItems(sounds, sharedPref.getInt(SP_SOUND,0), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                editor.putInt(SP_SOUND, i);
                editor.commit();

                alertDialog.dismiss();
                tv_sound.setText(sounds[sharedPref.getInt(SP_SOUND,0)]);

            }
        });

        alertDialog = builder.create();
        alertDialog.show();

    }


    public void ShowLanguageOptions() {

        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Select your language");
        builder.setSingleChoiceItems(values, sharedPref.getInt(SP_LANGUAGE,0), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                switch (i) {
                    case 0:
                        editor.putInt(SP_LANGUAGE,0);
                        editor.commit();
                        break;

                    case 1:
                        editor.putInt(SP_LANGUAGE,1);
                        editor.commit();
                        break;

                    case 2:
                        editor.putInt(SP_LANGUAGE,2);
                        editor.commit();
                        break;

                    case 3:
                        editor.putInt(SP_LANGUAGE,3);
                        editor.commit();
                        break;

                    case 4:
                        editor.putInt(SP_LANGUAGE,4);
                        editor.commit();
                        break;
                }

                alertDialog.dismiss();
                tv_language.setText(values[sharedPref.getInt(SP_LANGUAGE,0)]);

            }
        });

        alertDialog = builder.create();
        alertDialog.show();

    }

    public void resetSettings(View view) {

        editor.putInt(SP_LANGUAGE, 0);
        editor.putInt(SP_SOUND, 0);
        editor.putBoolean(SP_NOTIFICATION, false);
        editor.putInt(SP_SIZE, 1);
        editor.apply();

        switch_notification.setChecked(false);
        tv_language.setText(values[0]);
        tv_sound.setText(sounds[0]);
        tv_size.setText(sizes[1]);
        updateTextSizes(1);

        Snackbar.make(view,"Settings reset to default", Snackbar.LENGTH_SHORT).show();
        
    }
}