package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editText1;
    EditText editText2;
    TextView text;
    int sum;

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
        editText1 = findViewById(R.id.a);
        editText2 = findViewById(R.id.b);
        text = findViewById(R.id.tekst);
    }
    public void dodaj(View view){
        int liczba1 = Integer.parseInt(editText1.getText().toString());
        int liczba2 = Integer.parseInt(editText2.getText().toString());

        sum = liczba1 + liczba2;
        text.setText("Wynik: " + sum);
    }
    public void odejmij(View view){
        int liczba1 = Integer.parseInt(editText1.getText().toString());
        int liczba2 = Integer.parseInt(editText2.getText().toString());

        sum = liczba1 - liczba2;
        text.setText("Wynik: " + sum);
    }
    public void pomnoz(View view){
        int liczba1 = Integer.parseInt(editText1.getText().toString());
        int liczba2 = Integer.parseInt(editText2.getText().toString());

        sum = liczba1 * liczba2;
        text.setText("Wynik: " + sum);
    }
    public void podziel(View view){
        int liczba1 = Integer.parseInt(editText1.getText().toString());
        int liczba2 = Integer.parseInt(editText2.getText().toString());

        sum = liczba1 / liczba2;
        text.setText("Wynik: " + sum);
    }
}