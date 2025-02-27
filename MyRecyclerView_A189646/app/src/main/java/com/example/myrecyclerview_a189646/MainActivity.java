package com.example.myrecyclerview_a189646;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.myrecyclerview_a189646.adapter.VBshoeRecyclerViewAdapter;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    LinearLayoutManager linearLayoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        linearLayoutManager = new LinearLayoutManager(MainActivity.this);
        recyclerView.setLayoutManager(linearLayoutManager);

        List<VBshoe> allVBshoeInfor = getALLVBshoeInfor();
        VBshoeRecyclerViewAdapter vbshoeRecyclerViewAdapter = new VBshoeRecyclerViewAdapter(MainActivity.this,allVBshoeInfor);
        recyclerView.setAdapter(vbshoeRecyclerViewAdapter);
    }

    private List<VBshoe> getALLVBshoeInfor(){

        List<VBshoe> allVBshoe= new ArrayList<VBshoe>();

        allVBshoe.add(new VBshoe("Cyclone Speed 4",R.drawable.cyclone_speed_4));
        allVBshoe.add(new VBshoe("Gel Rocket 10",R.drawable.gel_rocket_10));
        allVBshoe.add(new VBshoe("Gel Rocket 11",R.drawable.gel_rocket_11));
        allVBshoe.add(new VBshoe("Lebron 20",R.drawable.lebron_20));
        allVBshoe.add(new VBshoe("Metarise",R.drawable.metarise));
        allVBshoe.add(new VBshoe("Netburner Ballistic",R.drawable.netburner_ballistic));
        allVBshoe.add(new VBshoe("MB 0.1",R.drawable.puma_mb));
        allVBshoe.add(new VBshoe("Rote Japan",R.drawable.rote_japan));
        allVBshoe.add(new VBshoe("Sky Elite",R.drawable.sky_elite));
        allVBshoe.add(new VBshoe("Upcourt 4",R.drawable.upcourt_4));
        allVBshoe.add(new VBshoe("Wave Lightning Neo",R.drawable.wave_lightning_neo));
        allVBshoe.add(new VBshoe("Wave Lightning Z6",R.drawable.wave_lightning_z6));
        allVBshoe.add(new VBshoe("Wave Momentum 2",R.drawable.wave_momentum_2));
        allVBshoe.add(new VBshoe("Wave Momentum 3",R.drawable.wave_momentum_3));

        return allVBshoe;

    }
}