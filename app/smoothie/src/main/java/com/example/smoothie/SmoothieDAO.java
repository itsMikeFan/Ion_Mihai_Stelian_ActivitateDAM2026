package com.example.smoothie;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SmoothieDAO {
    @Insert
    void insertSmoothie(Smoothie smoothie);

    @Query("SELECT * FROM Smoothie")
    List<Smoothie> getAllSmoothies();


    @Update
    void update(Smoothie smoothie);

    @Delete
    void delete(Smoothie smoothie);
}
