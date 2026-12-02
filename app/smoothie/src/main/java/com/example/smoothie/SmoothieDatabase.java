package com.example.smoothie;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Smoothie.class}, version=1)
public abstract class SmoothieDatabase extends RoomDatabase {
    public abstract SmoothieDAO getSmoothieDAO();
}
