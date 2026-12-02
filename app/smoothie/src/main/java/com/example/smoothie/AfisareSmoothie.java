package com.example.smoothie;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class AfisareSmoothie extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_smoothie);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        selectMethod();
        ListView lv = findViewById(R.id.LV_smoothies);
        ArrayAdapter<Smoothie> adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, MainActivity.smoothies);
        lv.setAdapter(adapter);
        lv.setOnItemClickListener((parent, view, id, position)->{
            Smoothie smoothie = MainActivity.smoothies.get(id);
            MainActivity.database.getSmoothieDAO().delete(smoothie);
            MainActivity.smoothies.remove(smoothie);
            adapter.notifyDataSetChanged();
        });

    }
    public void selectMethod() {
        List<Smoothie> smoothies=MainActivity.database.getSmoothieDAO().getAllSmoothies();
        MainActivity.smoothies = smoothies;
    }
}