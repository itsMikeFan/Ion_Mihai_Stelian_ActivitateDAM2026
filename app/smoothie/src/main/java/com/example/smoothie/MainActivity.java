package com.example.smoothie;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    static final String EXTRA_SMOOTHIE = "smoothie";

    public static SmoothieDatabase database;
    public static List<Smoothie> smoothies = new ArrayList<>();
    private TextView tvRezultat;

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != RESULT_OK || result.getData() == null) return;
                Smoothie s = result.getData().getParcelableExtra(EXTRA_SMOOTHIE);
                smoothies.add(s);
                if (s == null) return;
                tvRezultat.setText(s.toString());
//                Toast.makeText(this, s.toString(), Toast.LENGTH_LONG).show();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        database = Room.databaseBuilder(
                this,
                SmoothieDatabase.class,
                "SmoothieDatabase"
        ).allowMainThreadQueries().build();



        tvRezultat = findViewById(R.id.tvRezultat);
        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnAdaugaAI = findViewById(R.id.btnAdaugaAI);
        btnAdauga.setOnClickListener(v -> launcher.launch(new Intent(this, AdaugaSmoothieActivity.class)));
        btnAdaugaAI.setOnClickListener(v -> launcher.launch(new Intent(this, AdaugaSmoothieAIActivity.class)));
    }

    public void afisareSmoothies(View view){
        Intent it = new Intent(this, AfisareSmoothie.class);
        startActivity(it);
    }
    public void afisarePreferences(View view){
        Intent it = new Intent(this, AfisarePreferences.class);
        startActivity(it);
    }
    public void afisareSettings(View view){
        Intent it = new Intent(this, ActivitateSettings.class);
        startActivity(it);
    }
    public void loadSettings(){
        SharedPreferences sp;
        sp = getSharedPreferences("SETTINGS", MODE_PRIVATE);

    }

}
