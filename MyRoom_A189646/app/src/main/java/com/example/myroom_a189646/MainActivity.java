package com.example.myroom_a189646;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myroom_a189646.entities.VBshoe;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button btnSave,btnUpdate;
    EditText etName,etPrice;
    TextView tvVBshoeID;
    ListView lvVBshoe;

    ArrayAdapter<String> VBshoeListAdapter;
    ArrayList<String> VBshoesArray;
    ArrayList<Integer> VBshoesID;

    public static MyVBshoeDB myVBshoeDB;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSave = findViewById(R.id.btn_save);
        btnUpdate = findViewById(R.id.btn_update);
        etName = findViewById(R.id.et_name);
        etPrice = findViewById(R.id.et_price);

        tvVBshoeID = findViewById(R.id.tv_vbshoe_id);
        lvVBshoe = findViewById(R.id.lv_main);

        VBshoeListAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1);
        VBshoesArray = new ArrayList<String>();
        VBshoesID = new ArrayList<Integer>();

        myVBshoeDB = Room.databaseBuilder(MainActivity.this,MyVBshoeDB.class,"vbshoeDB").build();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(editTextisEmpty()) {
                    return;
                }
                saveVBshoe();
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editTextisEmpty()) {
                    return;
                }
                updateVBshoe();
            }
        });

        lvVBshoe.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                tvVBshoeID.setText(VBshoesID.get(position).toString());
            }
        });

        lvVBshoe.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(MainActivity.this);
                alertDialogBuilder.setTitle("Remove Volleyball Shoe");
                alertDialogBuilder.setMessage("Are you sure you want to remove the Volleyball Shoe: " + VBshoesID.get(position));
                alertDialogBuilder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        toast(getApplicationContext(),"Action Canceled");
                    }
                });

                alertDialogBuilder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        VBshoe vbshoe = new VBshoe(Integer.parseInt(VBshoesID.get(position).toString()));
                        deleteVBshoe(vbshoe);
                    }
                });
                alertDialogBuilder.show();

                return true;
            }
        });
    }

    public void saveVBshoe(){

        new Thread(new Runnable() {
            @Override
            public void run() {

                VBshoe vbshoe = new VBshoe(etName.getText().toString(),Float.parseFloat(etPrice.getText().toString()));
                myVBshoeDB.vbshoeDAO().insertVBshoe(vbshoe);
                toast(getApplicationContext(),"Volleyball Shoe Added");
                getAllVBshoe();

            }
        }).start();

    }

    public void updateVBshoe(){

        new Thread(new Runnable() {
            @Override
            public void run() {

                VBshoe vbshoe = new VBshoe(Integer.parseInt(tvVBshoeID.getText().toString()),
                        etName.getText().toString(),Float.parseFloat(etPrice.getText().toString()));
                myVBshoeDB.vbshoeDAO().updateVBshoe(vbshoe);

                toast(getApplicationContext(),"Volleyball Shoe Updated");
                getAllVBshoe();
            }
        }).start();

    }

    public void deleteVBshoe(final VBshoe vbshoe){

        new Thread(new Runnable() {
            @Override
            public void run() {

            myVBshoeDB.vbshoeDAO().deleteVBshoe(vbshoe);
            toast(getApplicationContext(),"Volleyball Shoe Removed");
            getAllVBshoe();
            }
        }).start();
    }

    public void getAllVBshoe(){

        VBshoesID.clear();
        VBshoesArray.clear();

        new Thread(new Runnable() {
            @Override
            public void run() {

                List<VBshoe> vbshoes = myVBshoeDB.vbshoeDAO().getALLVBshoe();
                String vbshoeInfor;
                for (VBshoe vbshoe:vbshoes)
                {
                    vbshoeInfor =   "ID: "   + vbshoe.getVBshoeID() +
                            "\nName: "   + vbshoe.getVBshoeName() +
                            " Price: "  + vbshoe.getVBshoePrice();
                    VBshoesArray.add(vbshoeInfor);
                    VBshoesID.add(vbshoe.getVBshoeID());

                }
                showDataInListView();
            }
        }).start();
    }

    public void showDataInListView(){

      MainActivity.this.runOnUiThread(new Runnable() {
          @Override
          public void run() {
              VBshoeListAdapter.clear();
              VBshoeListAdapter.addAll(VBshoesArray);
              lvVBshoe.setAdapter(VBshoeListAdapter);
          }
      });
    }

    private boolean editTextisEmpty(){

        if(TextUtils.isEmpty(etName.getText().toString())){

            etName.setError("Cannot be Empty");
        }

        if(TextUtils.isEmpty(etPrice.getText().toString())){

            etPrice.setError("Cannot be Empty");
        }

        if(TextUtils.isEmpty(etName.getText().toString())|| TextUtils.isEmpty(etPrice.getText().toString())){

            return true;
        } else
            return false;


    }

    public void toast(final Context context, final String text){

        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() {

            @Override

            public void run() {
                Toast.makeText(context,text,Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();

        getAllVBshoe();
    }
}