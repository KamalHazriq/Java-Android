package com.example.myroom_a189646.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.myroom_a189646.entities.VBshoe;

import java.util.List;

@Dao
public interface VBshoeDAO {

    @Insert
    void insertVBshoe(VBshoe vbshoe);

    @Update
    void updateVBshoe(VBshoe vbshoe);

    @Delete
    void deleteVBshoe(VBshoe vbshoe);


    @Query("Select * from vbshoes")
    List<VBshoe> getALLVBshoe();


}
