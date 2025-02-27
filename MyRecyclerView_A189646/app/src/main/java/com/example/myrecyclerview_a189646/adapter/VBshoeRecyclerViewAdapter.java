package com.example.myrecyclerview_a189646.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myrecyclerview_a189646.R;
import com.example.myrecyclerview_a189646.VBshoe;
import com.example.myrecyclerview_a189646.VBshoeDetailActivity;

import java.util.List;

public class VBshoeRecyclerViewAdapter extends RecyclerView.Adapter<VBshoeRecyclerViewAdapter.VBshoeViewHolder>{

    public List<VBshoe> VBshoeList;
    private Context context;

    public VBshoeRecyclerViewAdapter(Context context, List<VBshoe> VBshoeList ) {
        this.context=context;
        this.VBshoeList = VBshoeList;
    }

    @NonNull
    @Override
    public VBshoeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View VBshoe_row = LayoutInflater.from(parent.getContext()).inflate(R.layout.vbshoe_row,null);

       VBshoeViewHolder VBshoeVH= new VBshoeViewHolder(VBshoe_row);
        return VBshoeVH;
    }

    @Override
    public void onBindViewHolder(@NonNull VBshoeViewHolder holder, int position) {

        holder.tvVBshoeName.setText(VBshoeList.get(position).getName());
        holder.imgViewVBshoeImage.setImageResource(VBshoeList.get(position).getImage());
    }

    @Override
    public int getItemCount() {
        return VBshoeList.size();
    }

    public class VBshoeViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        public TextView tvVBshoeName;
        public ImageView imgViewVBshoeImage;


        public VBshoeViewHolder(View itemView) {
            super(itemView);
            tvVBshoeName = itemView.findViewById(R.id.tv_vbshoe_name_detail);
            imgViewVBshoeImage = itemView.findViewById(R.id.img_vbshoe);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            Toast.makeText(view.getContext(), "VB Shoe Name : " + VBshoeList.get(getAdapterPosition()).getName(),Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(view.getContext(), VBshoeDetailActivity.class);
            intent.putExtra("VBshoeName",VBshoeList.get(getAdapterPosition()).getName());

            view.getContext().startActivity(intent);
        }
    }

}
