package com.example.smoothie;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class AfisarePreferences extends AppCompatActivity {
    private List<Smoothie> smoothies_preferences = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_preferences);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        citestePreferinte();
        ListView lv = findViewById(R.id.LV_preferences);

        ArrayAdapter<Smoothie> adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, smoothies_preferences);
        lv.setAdapter(adapter);
    }

    public void citestePreferinte() {
        SharedPreferences sp;
        sp = getSharedPreferences("sharedPref", MODE_PRIVATE);

        String[] smoothies = sp.getString("smoothies", "").split(",");
        for(int i=0;i<smoothies.length;i++){
            System.out.println(smoothies[i]);
            String nume = sp.getString("nume_"+smoothies[i],"");
            String fruct = sp.getString("fruct_"+smoothies[i],"");
            String marime = sp.getString("marime_"+smoothies[i],"");

            Boolean isCuGheata = sp.getBoolean("gheata_"+smoothies[i],false);
            Boolean isVegan = sp.getBoolean("vegan_"+smoothies[i],false);

            Float rating = sp.getFloat("rating_"+smoothies[i],0);


            Smoothie s = new Smoothie(nume,fruct,marime,isCuGheata,isVegan,rating);
            smoothies_preferences.add(s);
        }


    }
}