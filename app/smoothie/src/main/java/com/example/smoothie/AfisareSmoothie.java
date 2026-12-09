package com.example.smoothie;

import android.content.SharedPreferences;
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

        lv.setOnItemLongClickListener((parent, view, id, position) -> {
            Smoothie smoothie = MainActivity.smoothies.get(id);
            salveazaSharePreferences(smoothie);
            Toast.makeText(this, "Smoothie salvat", Toast.LENGTH_SHORT).show();
            return true;
        });

    }
    public void selectMethod() {
        List<Smoothie> smoothies=MainActivity.database.getSmoothieDAO().getAllSmoothies();
        MainActivity.smoothies = smoothies;

    }
    public void salveazaSharePreferences(Smoothie s) {
        SharedPreferences sp;
        sp = getSharedPreferences("sharedPref", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        String smoothie_list = sp.getString("smoothies", "") + s.getNume() + ",";
        editor.putString("smoothies", smoothie_list);
        editor.putString("nume_"+s.getNume(), s.getNume());
        editor.putString("fruct_"+s.getNume(), s.getFruct());
        editor.putString("marime_"+s.getNume(), s.getMarime());

        editor.putBoolean("gheata_"+s.getNume(), s.isCuGheata());
        editor.putBoolean("vegan_"+s.getNume(), s.isVegan());
        editor.putFloat("rating_"+s.getNume(), s.getRating());

        editor.commit();
    }

}