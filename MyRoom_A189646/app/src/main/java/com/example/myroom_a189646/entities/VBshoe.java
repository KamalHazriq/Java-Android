package com.example.myroom_a189646.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vbshoes")
public class VBshoe {

    @NonNull
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo (name ="VBshoe_id")

    int VBshoeID;

    @NonNull
    @ColumnInfo (name ="VBshoe_name")
    String VBshoeName;

    @NonNull
    @ColumnInfo (name ="VBshoe_price")
    float VBshoePrice;

    public VBshoe(int VBshoeID) {
        this.VBshoeID = VBshoeID;
    }

    public VBshoe(@NonNull String VBshoeName, float VBshoePrice) {
        this.VBshoeName = VBshoeName;
        this.VBshoePrice = VBshoePrice;
    }

    public VBshoe(int VBshoeID, @NonNull String VBshoeName, float VBshoePrice) {
        this.VBshoeID = VBshoeID;
        this.VBshoeName = VBshoeName;
        this.VBshoePrice = VBshoePrice;
    }

    public VBshoe() {
    }

    public int getVBshoeID() {
        return VBshoeID;
    }

    public void setVBshoeID(int VBshoeID) {
        this.VBshoeID = VBshoeID;
    }

    @NonNull
    public String getVBshoeName() {
        return VBshoeName;
    }

    public void setVBshoeName(@NonNull String VBshoeName) {
        this.VBshoeName = VBshoeName;
    }

    public float getVBshoePrice() {
        return VBshoePrice;
    }

    public void setVBshoePrice(float VBshoePrice) {
        this.VBshoePrice = VBshoePrice;
    }
}
