package com.example.smoothie;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;


public class AdaugaSmoothieAIActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_smoothie_ai);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etNume = findViewById(R.id.etNume);
        Spinner spFruct = findViewById(R.id.spFruct);
        RadioGroup rgMarime = findViewById(R.id.rgMarime);
        CheckBox cbGheata = findViewById(R.id.cbGheata);
        Switch swVegan = findViewById(R.id.swVegan);
        RatingBar rbRating = findViewById(R.id.rbRating);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        spFruct.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                getResources().getStringArray(R.array.fructe)));

        btnSalveaza.setOnClickListener(v -> {
            String nume = etNume.getText().toString().trim();
            if (nume.isEmpty()) {
                etNume.setError(getString(R.string.eroare_nume));
                return;
            }
            String marime = rgMarime.getCheckedRadioButtonId() == R.id.rbS ? "S"
                    : rgMarime.getCheckedRadioButtonId() == R.id.rbL ? "L" : "M";
            Smoothie s = new Smoothie(nume, spFruct.getSelectedItem().toString(), marime,
                    cbGheata.isChecked(), swVegan.isChecked(), rbRating.getRating());

            salveazaInFisier(s);
            insertMethod(s);


            setResult(RESULT_OK, new Intent().putExtra(MainActivity.EXTRA_SMOOTHIE, s));
            finish();
        });


    }

    public void salveazaInFisier(Smoothie s) {
        try {
            FileOutputStream fos;
            fos = openFileOutput("fisier", MODE_PRIVATE);
            String nume = s.getNume() + ',';
            fos.write(nume.getBytes());

            String fruct = s.getFruct() + ',';
            fos.write(fruct.getBytes());

            String marime = s.getMarime() + ',';
            fos.write(marime.getBytes());

            String cugheata = String.valueOf(s.isCuGheata()) + ',';
            fos.write(cugheata.getBytes());

            String vegan = String.valueOf(s.isVegan()) + ',';
            fos.write(vegan.getBytes());

            String rating = String.valueOf(s.getRating());
            fos.write(rating.getBytes());
            fos.write("\n".getBytes());

            fos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void insertMethod(Smoothie s) {
        MainActivity.database.getSmoothieDAO().insertSmoothie(s);
    }

}
