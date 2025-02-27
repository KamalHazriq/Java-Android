package com.example.myroom_a189646;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.myroom_a189646.dao.VBshoeDAO;
import com.example.myroom_a189646.entities.VBshoe;

@Database(entities = {VBshoe.class},version = 1)
public abstract class MyVBshoeDB extends RoomDatabase {

    public abstract VBshoeDAO vbshoeDAO();

}
